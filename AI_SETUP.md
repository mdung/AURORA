# Financial AI Provider Setup Guide

## Architecture
AURORA features a decoupled `AIProvider` interface powering the **Aurora Assistant**.

```text
               ┌────────────────┐
               │   AIProvider   │
               └───────┬────────┘
                       │
       ┌───────────────┼───────────────┐
       │                               │
┌──────────────┐               ┌──────────────┐
│ MockProvider │               │ OpenAIProvider│
└──────────────┘               └──────────────┘
```

## Configuration
* `AI_PROVIDER=mock`: Default provider. Grounded in actual database metrics (USD net exposure, pending approvals, low balance accounts). Requires zero external API credentials.
* `AI_PROVIDER=openai`: Configures OpenAI Provider reading `OPENAI_API_KEY` and `OPENAI_MODEL`.

*Note: All AI outputs are advisory and never execute financial transactions autonomously.*
