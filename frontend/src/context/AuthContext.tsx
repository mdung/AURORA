import React, { createContext, useContext, useState, useEffect } from 'react';
import { UserInfo } from '../types';
import { api, getAuthToken, setAuthToken, removeAuthToken } from '../services/api';
import i18n from '../i18n';

interface AuthContextType {
  user: UserInfo | null;
  loading: boolean;
  login: (credentials: any) => Promise<void>;
  logout: () => void;
  setLanguage: (lang: string) => void;
  setTheme: (theme: string) => void;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export const AuthProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const [user, setUser] = useState<UserInfo | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const token = getAuthToken();
    if (token) {
      api.getCurrentUser()
        .then((userData) => {
          setUser(userData);
          if (userData.preferredLanguage) {
            i18n.changeLanguage(userData.preferredLanguage);
          }
        })
        .catch(() => removeAuthToken())
        .finally(() => setLoading(false));
    } else {
      setLoading(false);
    }
  }, []);

  const login = async (credentials: any) => {
    const res = await api.login(credentials);
    setAuthToken(res.accessToken);
    setUser(res.user);
    if (res.user.preferredLanguage) {
      i18n.changeLanguage(res.user.preferredLanguage);
    }
  };

  const logout = () => {
    removeAuthToken();
    setUser(null);
  };

  const setLanguage = (lang: string) => {
    i18n.changeLanguage(lang);
    if (user) {
      setUser({ ...user, preferredLanguage: lang });
      api.updatePreferences({ language: lang }).catch(() => {});
    }
  };

  const setTheme = (theme: string) => {
    if (user) {
      setUser({ ...user, preferredTheme: theme });
      api.updatePreferences({ theme }).catch(() => {});
    }
  };

  return (
    <AuthContext.Provider value={{ user, loading, login, logout, setLanguage, setTheme }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth must be used within AuthProvider');
  return ctx;
};
