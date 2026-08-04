import { create } from 'zustand';

// Define the shape of our User data
interface User {
    name: string;
    email: string;
}

// Define everything our Auth Store will hold
interface AuthState {
    user: User | null;
    token: string | null;
    isAuthenticated: boolean;
    login: (user: User, token: string) => void;
    logout: () => void;
}

// Create the actual Zustand store
export const useAuthStore = create<AuthState>((set) => ({
    // Initial state: Check if a token already exists in the browser's storage
    user: null, 
    token: localStorage.getItem('token') || null,
    isAuthenticated: !!localStorage.getItem('token'),
    
    // The login action: saves the token and updates the app state
    login: (user, token) => {
        localStorage.setItem('token', token);
        set({ user, token, isAuthenticated: true });
    },
    
    // The logout action: deletes the token and resets the state
    logout: () => {
        localStorage.removeItem('token');
        set({ user: null, token: null, isAuthenticated: false });
    },
}));