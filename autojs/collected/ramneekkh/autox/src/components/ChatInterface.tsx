import React, { useState, useEffect, useRef, forwardRef, useImperativeHandle } from 'react';
import { ai, SYSTEM_INSTRUCTION, updateFormTool, showRecommendationsTool } from '../lib/gemini';
import { OnboardingForm, Message, cn } from '../lib/utils';
import { Mic, MicOff, Volume2, VolumeX, Sparkles, Send } from 'lucide-react';
import { motion, AnimatePresence } from 'motion/react';
import { Modality } from '@google/genai';
import { AudioStreamer, AudioRecorder } from '../lib/audioManager';

export interface RecommendedProduct {
  productId: string;
  productName: string;
  category: string;
  reason: string;
  interestRate?: string;
  feeInfo?: string;
  features?: string[];
}

interface ChatProps {
  onFormUpdate: (data: Partial<OnboardingForm>) => void;
  onRecommendations: (recs: RecommendedProduct[]) => void;
}

export interface ChatInterfaceRef {
  sendSystemMessage: (text: string) => void;
}

export const ChatInterface = forwardRef<ChatInterfaceRef, ChatProps>(({ onFormUpdate, onRecommendations }, ref) => {
  const [messages, setMessages] = useState<Message[]>([
    { 
      role: 'model', 
      content: "Sawatdee ka! I'm Chaiyo, your AutoX loan specialist. 🇹🇭 Got a motorcycle, car, or pickup? Upload its photo to get an instant valuation & approved cash limit in under 10 minutes—and you keep your wheels to drive! Sawatdee ka!", 
      isInitial: true 
    }
  ]);
  const [isLoading, setIsLoading] = useState(false);
  const [isSpeaking, setIsSpeaking] = useState(false);
  const [isListening, setIsListening] = useState(false);
  
  const messagesEndRef = useRef<HTMLDivElement>(null);
  const sessionRef = useRef<any>(null);
  const sessionPromiseRef = useRef<Promise<any> | null>(null);
  const streamerRef = useRef<AudioStreamer | null>(null);
  const recorderRef = useRef<AudioRecorder | null>(null);

  useImperativeHandle(ref, () => ({
    sendSystemMessage: async (text: string) => {
      // Add the system message to the visible list as a friendly assistant note!
      setMessages(prev => [...prev, { role: 'model', content: text }]);
      
      if (sessionRef.current) {
         try {
           sessionRef.current.sendRealtimeInput([{ text: `[SYSTEM] ${text}` }]);
         } catch(e) { console.error(e); }
      }
    }
  }));

  const startLiveMode = async () => {
    if (!streamerRef.current) streamerRef.current = new AudioStreamer();
    if (!recorderRef.current) recorderRef.current = new AudioRecorder();

    setIsLoading(true);
    try {
      const p = ai.live.connect({
        model: "gemini-3.1-flash-live-preview",
        config: {
          responseModalities: [Modality.AUDIO],
          speechConfig: {
            voiceConfig: { prebuiltVoiceConfig: { voiceName: "Kore" } } 
          },
          systemInstruction: SYSTEM_INSTRUCTION,
          tools: [{ functionDeclarations: [updateFormTool, showRecommendationsTool] }],
        },
        callbacks: {
          onopen: () => {
             setIsLoading(false);
             setIsListening(true);
             recorderRef.current?.start((base64Data) => {
               p.then(s => s.sendRealtimeInput({
                 audio: { data: base64Data, mimeType: 'audio/pcm;rate=16000' }
               }));
             });
          },
          onmessage: async (message: any) => {
             if (message.serverContent?.interrupted) {
                streamerRef.current?.stop();
                setIsSpeaking(false);
             }
             if (message.serverContent?.modelTurn) {
                setIsSpeaking(true);
                const parts = message.serverContent.modelTurn.parts;
                for (const part of parts) {
                   if (part.inlineData && part.inlineData.data) {
                     streamerRef.current?.addPCM16(part.inlineData.data);
                   }
                }
             }
             if (message.serverContent?.turnComplete) {
                // Done speaking
             }
             if (message.toolCall) {
                const functionCalls = message.toolCall.functionCalls;
                if (!functionCalls) return;
                const functionResponsesList = [];
                for (const call of functionCalls) {
                   if (call.name === 'update_onboarding_form') {
                      onFormUpdate(call.args as Partial<OnboardingForm>);
                      functionResponsesList.push({
                         id: call.id,
                         name: call.name,
                         response: { status: "success" }
                      });
                   } else if (call.name === 'show_recommendations') {
                      onRecommendations(call.args.recommendations as RecommendedProduct[]);
                      functionResponsesList.push({
                         id: call.id,
                         name: call.name,
                         response: { status: "displayed_to_user" }
                      });
                   }
                }
                p.then(s => s.sendToolResponse({ functionResponses: functionResponsesList }));
             }
          },
          onerror: (err: any) => {
             console.error("Live API Error:", err);
             stopLiveMode();
          },
          onclose: () => {
             console.log("Live API Closed");
             stopLiveMode();
          }
        }
      });
      sessionPromiseRef.current = p;
      const session = await p;
      sessionRef.current = session;
    } catch(err) {
      console.error("Failed to start Live API", err);
      setIsLoading(false);
    }
  };

  const stopLiveMode = () => {
    setIsListening(false);
    setIsSpeaking(false);
    if (recorderRef.current) {
      recorderRef.current.stop();
      recorderRef.current = null;
    }
    if (streamerRef.current) {
      streamerRef.current.stop();
      streamerRef.current = null;
    }
    if (sessionRef.current) {
      try { sessionRef.current.close(); } catch(e) { }
      sessionRef.current = null;
    }
    sessionPromiseRef.current = null;
  };

  const toggleListening = () => {
    if (isListening) {
      stopLiveMode();
    } else {
      startLiveMode();
    }
  };

  useEffect(() => {
    messagesEndRef.current?.scrollIntoView({ behavior: "smooth" });
  }, [messages]);

  useEffect(() => {
    return () => {
      stopLiveMode();
    };
  }, []);

  return (
    <div className="flex flex-col h-full p-8 text-white">
      {/* Header */}
      <div className="flex items-center justify-between mb-10">
        <div className="flex items-center space-x-3">
          <div className="w-10 h-10 bg-orange-500 rounded-xl flex items-center justify-center shadow-lg shadow-orange-500/20">
            <Sparkles className="w-6 h-6 text-slate-950" />
          </div>
          <div>
            <h1 className="text-xl font-extrabold tracking-tight text-orange-400">AutoX</h1>
            <p className="text-[9px] font-bold text-slate-400 uppercase tracking-widest mt-0.5">Ngern Chaiyo (SCBX)</p>
          </div>
        </div>
      </div>

      {/* Visualizer Area */}
      <div className="mb-10 mt-10">
        <div className="relative">
          <div className="w-56 h-56 mx-auto rounded-full border-2 border-orange-500/20 flex items-center justify-center">
            <motion.div 
              animate={{ 
                scale: isListening ? [1, 1.1, 1] : 1,
                opacity: isListening ? [0.3, 0.6, 0.3] : 0.1
              }}
              transition={{ repeat: Infinity, duration: 2 }}
              className="w-40 h-40 rounded-full bg-gradient-to-tr from-orange-600 to-yellow-400 blur-xl"
            />
            <div className="absolute inset-0 flex items-center justify-center">
              <div className="flex items-end space-x-1.5 h-12">
                {[0.4, 0.7, 0.3, 0.9, 0.5].map((h, i) => (
                  <motion.div
                    key={i}
                    animate={{ 
                      height: isLoading || isSpeaking ? [20, 60, 20] : (isListening ? [10, 30, 10] : 10),
                    }}
                    transition={{ 
                      repeat: Infinity, 
                      duration: isLoading || isSpeaking ? 0.4 : 0.8, 
                      delay: i * 0.1 
                    }}
                    className={cn(
                      "w-1.5 rounded-full",
                      i % 2 === 0 ? "bg-orange-400" : "bg-white"
                    )}
                    style={{ height: `${h * 100}%` }}
                  />
                ))}
              </div>
            </div>
          </div>
          <div className="text-center mt-6">
            <span className="text-[10px] uppercase tracking-[0.3em] font-bold transition-colors duration-300 text-slate-400">
              {isLoading ? "Connecting..." : isListening ? (isSpeaking ? "Chaiyo is Speaking..." : "Listening...") : "Voice Mode Disabled"}
            </span>
          </div>
        </div>
      </div>

      {/* Messages Box */}
      <div className="flex-1 overflow-y-auto space-y-6 mb-6 pr-2 scrollbar-none">
        <AnimatePresence initial={false}>
          {messages.map((msg, i) => (
            <motion.div
              key={i}
              initial={{ opacity: 0, x: msg.role === 'user' ? 20 : -20 }}
              animate={{ opacity: 1, x: 0 }}
              className={cn(
                "p-5 rounded-2xl border transition-all duration-300 text-left",
                msg.role === 'model' 
                  ? "bg-slate-850/80 border-slate-800 text-slate-200 italic text-sm leading-relaxed" 
                  : "bg-orange-600/10 border-orange-500/20 text-orange-200 ml-8 text-xs"
              )}
            >
              {msg.content}
            </motion.div>
          ))}
        </AnimatePresence>
        <div ref={messagesEndRef} />
      </div>

      {/* Call Activation Button */}
      <div className="mt-auto flex flex-col items-center justify-center">
        <button
            type="button"
            onClick={toggleListening}
            className={cn(
              "p-6 rounded-full transition-all duration-300 shadow-xl hover:scale-[1.08]",
              isListening 
                ? "text-white bg-red-500 hover:bg-red-400 shadow-red-500/20 animate-pulse" 
                : "text-slate-950 bg-orange-500 hover:bg-orange-400 shadow-orange-500/20"
            )}
            title={isListening ? "Stop Call" : "Start Live Call"}
          >
            {isListening ? <MicOff className="w-8 h-8" /> : <Mic className="w-8 h-8 text-slate-950" />}
          </button>
        <p className="mt-6 text-slate-500 text-[10px] uppercase tracking-widest text-center font-bold">
          {isListening ? "Call in progress" : "Tap to speak with Chaiyo"}
        </p>
      </div>
    </div>
  );
});
