'use client';

import { useState, useRef, useEffect } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { Mic, Send, Wrench, User, Bot, AlertCircle } from 'lucide-react';

// Declare Web Speech API types for TypeScript
interface SpeechRecognitionInstance {
  continuous: boolean;
  interimResults: boolean;
  onstart: (() => void) | null;
  onend: (() => void) | null;
  onerror: ((event: { error: string }) => void) | null;
  onresult: ((event: { results: { 0: { transcript: string } }[] }) => void) | null;
  start: () => void;
  abort: () => void;
}

interface SpeechRecognitionConstructor {
  new (): SpeechRecognitionInstance;
}

declare global {
  interface Window {
    SpeechRecognition?: SpeechRecognitionConstructor;
    webkitSpeechRecognition?: SpeechRecognitionConstructor;
  }
}

interface Message {
  id: string;
  role: 'user' | 'assistant';
  content: string;
}

// THE M-PESA SIMULATION WIDGET
function MpesaWidget() {
  const [paymentState, setPaymentState] = useState<'idle' | 'waiting' | 'success'>('idle');

  const handlePayment = () => {
    setPaymentState('waiting');
    // Simulate the user typing their PIN on their phone (3 seconds)
    setTimeout(() => setPaymentState('success'), 3000);
  };

  if (paymentState === 'success') {
    return (
      <div className="mt-4 p-4 bg-green-50 border border-green-200 rounded-xl flex items-center gap-3">
        <div className="w-8 h-8 bg-green-500 rounded-full flex items-center justify-center text-white font-bold">✓</div>
        <div>
          <p className="text-sm font-bold text-green-800">Payment Received - KES 500</p>
          <p className="text-xs text-green-600">Your slot is fully confirmed. See you soon!</p>
        </div>
      </div>
    );
  }

  return (
    <div className="mt-4 p-4 bg-slate-50 border border-slate-200 rounded-xl">
      <p className="text-sm text-slate-600 mb-3 font-medium">To secure this slot, a commitment fee of KES 500 is required.</p>
      <button 
        onClick={handlePayment}
        disabled={paymentState === 'waiting'}
        className="w-full py-3 bg-[#52b520] hover:bg-[#429518] text-white rounded-lg font-bold flex items-center justify-center gap-2 transition-all"
      >
        {paymentState === 'waiting' ? (
          <>
            <span className="w-4 h-4 border-2 border-white border-t-transparent rounded-full animate-spin"></span>
            Waiting for M-Pesa PIN...
          </>
        ) : (
          "Pay with M-Pesa"
        )}
      </button>
    </div>
  );
}

export default function AutoXpressConcierge() {
  const [messages, setMessages] = useState<Message[]>([]);
  const [input, setInput] = useState('');
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [isListening, setIsListening] = useState(false);
  const [voiceError, setVoiceError] = useState<string | null>(null);
  
  // Use ref to avoid stale closure in async handlers
  const messagesRef = useRef<Message[]>([]);
  
  // Keep ref in sync with state
  useEffect(() => {
    messagesRef.current = messages;
  }, [messages]);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!input.trim() || isLoading) return;

    const userMessage = input.trim();
    setInput('');
    setIsLoading(true);
    setError(null);

    // Add user message to chat
    const newUserMessage: Message = {
      id: Date.now().toString(),
      role: 'user',
      content: userMessage,
    };
    setMessages(prev => [...prev, newUserMessage]);

    // Use ref to get latest messages to avoid race condition
    const currentMessages = [...messagesRef.current, newUserMessage];
    
    try {
      const apiUrl = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8000';
      const response = await fetch(`${apiUrl}/chat`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          messages: currentMessages.map(m => ({ 
            role: m.role, 
            content: m.content 
          }))
        }),
      });

      if (!response.ok) {
        throw new Error(await response.text());
      }

      const responseText = await response.text();

      const assistantMessage: Message = {
        id: (Date.now() + 1).toString(),
        role: 'assistant',
        content: responseText,
      };
      setMessages(prev => [...prev, assistantMessage]);
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to connect to Foreman');
    } finally {
      setIsLoading(false);
    }
  };

  // VOICE-TO-TEXT (Web Speech API)
  const toggleListening = () => {
    // Type-safe Speech Recognition access with proper typing
    const win = typeof window !== 'undefined' ? window : null;
    const SpeechRecognition = win && (win.SpeechRecognition || (win as unknown as { webkitSpeechRecognition?: typeof win.SpeechRecognition }).webkitSpeechRecognition);
    
    if (!SpeechRecognition) {
      setVoiceError("Voice input is not supported in this browser. Try Chrome or Edge.");
      return;
    }

    const recognition = new SpeechRecognition();
    recognition.continuous = false;
    recognition.interimResults = false;
    
    recognition.onstart = () => {
      setIsListening(true);
      setVoiceError(null);
    };
    
    recognition.onend = () => setIsListening(false);
    
    // Use any for error event since TypeScript DOM types vary by browser
    // eslint-disable-next-line @typescript-eslint/no-explicit-any
    recognition.onerror = (event: any) => {
      setVoiceError(event.error === 'not-allowed' 
        ? "Microphone access denied. Please enable microphone permissions." 
        : `Voice recognition error: ${event.error}`);
      setIsListening(false);
    };
    
    // eslint-disable-next-line @typescript-eslint/no-explicit-any
    recognition.onresult = (event: any) => {
      const transcript = event.results[0]?.[0]?.transcript;
      if (transcript) {
        setInput(transcript);
      }
    };

    recognition.start();
  };

  return (
    <div className="flex flex-col h-screen bg-slate-50 text-slate-900 font-sans">
      {/* 1. BRANDED HEADER */}
      <header className="bg-white border-b px-6 py-4 flex justify-between items-center shadow-sm">
        <div className="flex items-center gap-2">
          <div className="bg-red-600 p-2 rounded-lg">
            <Wrench className="text-white w-5 h-5" />
          </div>
          <h1 className="text-xl font-bold tracking-tight">
            AutoXpress <span className="text-red-600">Concierge</span>
          </h1>
        </div>
        <div className="flex items-center gap-2 text-xs font-semibold uppercase tracking-wider text-slate-400">
          <span className="relative flex h-2 w-2">
            <span className="animate-ping absolute inline-flex h-full w-full rounded-full bg-green-400 opacity-75"></span>
            <span className="relative inline-flex rounded-full h-2 w-2 bg-green-500"></span>
          </span>
          Foreman Online
        </div>
      </header>

      {/* 2. CHAT AREA */}
      <div className="flex-1 overflow-y-auto p-4 md:p-8 space-y-6">
        {messages.length === 0 && (
          <div className="h-full flex flex-col items-center justify-center text-center space-y-4">
            <Bot className="w-12 h-12 text-slate-300" />
            <h2 className="text-lg font-medium text-slate-500">Habari! How can I help with your vehicle today?</h2>
            <p className="text-sm text-slate-400 max-w-xs">Try: &quot;I need a 10k service for my Toyota at the Thika branch.&quot;</p>
          </div>
        )}

        {messages.map((m) => (
          <motion.div
            key={m.id}
            initial={{ opacity: 0, y: 10 }}
            animate={{ opacity: 1, y: 0 }}
            className={`flex ${m.role === 'user' ? 'justify-end' : 'justify-start'}`}
          >
            <div className={`flex gap-3 max-w-[85%] md:max-w-[70%] ${m.role === 'user' ? 'flex-row-reverse' : 'flex-row'}`}>
              <div className={`w-8 h-8 rounded-full flex items-center justify-center shrink-0 ${
                m.role === 'user' ? 'bg-red-100 text-red-600' : 'bg-slate-800 text-white'
              }`}>
                {m.role === 'user' ? <User size={16} /> : <Wrench size={16} />}
              </div>
              <div className={`p-4 rounded-2xl shadow-sm leading-relaxed ${
                m.role === 'user' ? 'bg-red-600 text-white' : 'bg-white border border-slate-200'
              }`}>
                {/* Check for MPESA_PROMPT tag */}
                {m.content.includes('[MPESA_PROMPT]') ? (
                  <>
                    {/* Render the text, but strip out the secret tag */}
                    <span>{m.content.replace('[MPESA_PROMPT]', '')}</span>
                    {/* Render the interactive widget */}
                    <MpesaWidget />
                  </>
                ) : (
                  <span>{m.content}</span>
                )}
              </div>
            </div>
          </motion.div>
        ))}

        {/* AGENT THINKING STATE */}
        <AnimatePresence>
          {isLoading && (
            <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="flex gap-3 items-center text-slate-400 italic text-sm">
              <div className="w-8 h-8 bg-slate-100 rounded-full flex items-center justify-center animate-spin">
                <Wrench size={14} />
              </div>
              Foreman is checking the workshop database...
            </motion.div>
          )}
        </AnimatePresence>
        
        {error && (
          <div className="flex items-center gap-2 text-red-500 text-sm bg-red-50 p-3 rounded-lg border border-red-100">
            <AlertCircle size={16} />
            {error}
          </div>
        )}
        
        {voiceError && (
          <div className="flex items-center gap-2 text-amber-600 text-sm bg-amber-50 p-3 rounded-lg border border-amber-100">
            <AlertCircle size={16} />
            {voiceError}
          </div>
        )}
      </div>

      {/* 3. INPUT AREA */}
      <footer className="p-4 md:p-6 bg-white border-t">
        <form 
          onSubmit={handleSubmit}
          className="max-w-4xl mx-auto flex gap-2 items-center"
        >
          <button
            type="button"
            onClick={toggleListening}
            className={`p-4 rounded-xl transition-all ${
              isListening ? 'bg-red-100 text-red-600 animate-pulse' : 'bg-slate-100 text-slate-500 hover:bg-slate-200'
            }`}
          >
            <Mic size={20} />
          </button>
          
          <input
            className="flex-1 p-4 bg-slate-100 rounded-xl outline-none border border-transparent focus:border-red-600/30 text-slate-900"
            value={input}
            placeholder="Type your request..."
            onChange={(e) => setInput(e.target.value)}
            autoFocus
          />
          
          <button
            type="submit"
            disabled={isLoading || !input.trim()}
            className="p-4 bg-red-600 text-white rounded-xl hover:bg-red-700 disabled:opacity-50 disabled:hover:bg-red-600 transition-all shadow-lg flex items-center gap-2 font-bold"
          >
            <Send size={20} />
          </button>
        </form>
      </footer>
    </div>
  );
}
