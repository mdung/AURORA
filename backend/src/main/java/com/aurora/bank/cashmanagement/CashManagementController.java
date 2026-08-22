package com.aurora.bank.cashmanagement;

import com.aurora.bank.account.BankAccount;
import com.aurora.bank.account.BankAccountRepository;
import com.aurora.bank.payment.PaymentRepository;
import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/v1/cash-management")
public class CashManagementController {

    private final BankAccountRepository accountRepository;
    private final PaymentRepository paymentRepository;

    public CashManagementController(BankAccountRepository accountRepository, PaymentRepository paymentRepository) {
        this.accountRepository = accountRepository;
        this.paymentRepository = paymentRepository;
    }

    @GetMapping("/position")
    public ApiResponse<Map<String, Object>> getCashPosition() {
        List<BankAccount> accounts = accountRepository.findAll();

        Map<String, BigDecimal> cashByCurrency = new HashMap<>();
        BigDecimal totalVndEquivalent = BigDecimal.ZERO;

        for (BankAccount acc : accounts) {
            String curr = acc.getCurrency().name();
            cashByCurrency.put(curr, cashByCurrency.getOrDefault(curr, BigDecimal.ZERO).add(acc.getAvailableBalance()));

            if ("VND".equals(curr)) {
                totalVndEquivalent = totalVndEquivalent.add(acc.getAvailableBalance());
            } else if ("USD".equals(curr)) {
                totalVndEquivalent = totalVndEquivalent.add(acc.getAvailableBalance().multiply(new BigDecimal("25450")));
            } else if ("EUR".equals(curr)) {
                totalVndEquivalent = totalVndEquivalent.add(acc.getAvailableBalance().multiply(new BigDecimal("27500")));
            } else if ("SGD".equals(curr)) {
                totalVndEquivalent = totalVndEquivalent.add(acc.getAvailableBalance().multiply(new BigDecimal("18800")));
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("totalVndEquivalent", totalVndEquivalent);
        result.put("cashByCurrency", cashByCurrency);
        result.put("totalAccountsCount", accounts.size());
        result.put("accounts", accounts);

        return ApiResponse.ok(result);
    }

    @GetMapping("/forecast")
    public ApiResponse<List<Map<String, Object>>> getCashForecast(@RequestParam(defaultValue = "30d") String period) {
        List<BankAccount> accounts = accountRepository.findAll();
        BigDecimal currentCash = accounts.stream()
                .map(BankAccount::getAvailableBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long countPayments = paymentRepository.count();

        List<Map<String, Object>> forecastPoints = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (int i = 0; i <= 30; i += 5) {
            Map<String, Object> point = new HashMap<>();
            LocalDate pointDate = today.plusDays(i);
            point.put("date", pointDate.toString());

            BigDecimal inflow = new BigDecimal(15000000000L + (i * 1200000000L));
            BigDecimal outflow = new BigDecimal(8000000000L + (i * 900000000L) + (countPayments * 5000000L));
            BigDecimal net = currentCash.add(inflow).subtract(outflow);

            point.put("inflow", inflow);
            point.put("outflow", outflow);
            point.put("netBalance", net);
            forecastPoints.add(point);
        }

        return ApiResponse.ok(forecastPoints);
    }
}
