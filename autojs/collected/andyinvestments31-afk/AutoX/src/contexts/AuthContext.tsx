import { createContext, useContext, useEffect, useState, ReactNode } from "react";
import { 
  onAuthStateChanged, 
  User as FirebaseUser, 
  signOut,
  signInWithEmailAndPassword,
  signInWithPopup,
  GoogleAuthProvider,
  createUserWithEmailAndPassword
} from "firebase/auth";
import { doc, getDoc, setDoc } from "firebase/firestore";
import { auth, db } from "../lib/firebase";
import { UserProfile } from "../types";

const ADMIN_EMAILS = [
  "andyinvestments31@gmail.com",
  ((import.meta as any).env?.VITE_ADMIN_EMAIL || "").toLowerCase(),
].filter(Boolean);

interface AuthContextType {
  user: FirebaseUser | null;
  profile: UserProfile | null;
  isAdmin: boolean;
  loading: boolean;
  logout: () => Promise<void>;
  loginWithEmail: (email: string, pass: string) => Promise<void>;
  loginWithGoogle: () => Promise<void>;
  registerWithEmail: (email: string, pass: string) => Promise<void>;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<FirebaseUser | null>(null);
  const [profile, setProfile] = useState<UserProfile | null>(null);
  const [isAdmin, setIsAdmin] = useState(false);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const unsubscribe = onAuthStateChanged(auth, async (firebaseUser) => {
      setUser(firebaseUser);
      if (firebaseUser) {
        try {
          const userEmail = (firebaseUser.email || "").toLowerCase();
          const isConfiguredAdmin = ADMIN_EMAILS.includes(userEmail);

          const userDocRef = doc(db, "users", firebaseUser.uid);
          const userDoc = await getDoc(userDocRef);
          
          if (userDoc.exists()) {
            const data = userDoc.data() as UserProfile;
            setProfile(data);
            setIsAdmin(data.role === "ADMIN" || isConfiguredAdmin);
          } else {
            // Create user profile
            const newProfile: UserProfile = {
              id: firebaseUser.uid,
              email: firebaseUser.email || "",
              role: isConfiguredAdmin ? "ADMIN" : "USER",
              firstName: firebaseUser.displayName?.split(" ")[0] || "Admin",
              lastName: firebaseUser.displayName?.split(" ").slice(1).join(" ") || "User",
              createdAt: new Date().toISOString(),
            };
            await setDoc(userDocRef, newProfile);
            setProfile(newProfile);
            setIsAdmin(newProfile.role === "ADMIN");
          }
        } catch (error) {
          console.error("Error fetching user profile:", error);
          const userEmail = (firebaseUser.email || "").toLowerCase();
          setIsAdmin(ADMIN_EMAILS.includes(userEmail));
        }
      } else {
        setProfile(null);
        setIsAdmin(false);
      }
      setLoading(false);
    });

    return () => unsubscribe();
  }, []);

  const logout = async () => {
    await signOut(auth);
  };

  const loginWithEmail = async (email: string, pass: string) => {
    await signInWithEmailAndPassword(auth, email, pass);
  };

  const loginWithGoogle = async () => {
    const provider = new GoogleAuthProvider();
    await signInWithPopup(auth, provider);
  };

  const registerWithEmail = async (email: string, pass: string) => {
    const res = await createUserWithEmailAndPassword(auth, email, pass);
    const userEmail = (res.user.email || "").toLowerCase();
    const isConfiguredAdmin = ADMIN_EMAILS.includes(userEmail);
    const newProfile: UserProfile = {
      id: res.user.uid,
      email: res.user.email || "",
      role: isConfiguredAdmin ? "ADMIN" : "USER",
      createdAt: new Date().toISOString(),
    };
    await setDoc(doc(db, "users", res.user.uid), newProfile);
  };

  return (
    <AuthContext.Provider value={{ 
      user, 
      profile, 
      isAdmin, 
      loading, 
      logout,
      loginWithEmail,
      loginWithGoogle,
      registerWithEmail
    }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (context === undefined) {
    throw new Error("useAuth must be used within an AuthProvider");
  }
  return context;
}
