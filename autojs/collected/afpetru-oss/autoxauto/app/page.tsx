
"use client";

import React, { useMemo, useState } from "react";
import { motion, AnimatePresence, useMotionValue } from "framer-motion";
import { X, Heart, Filter, Star, LogIn, UserPlus, Upload, Car } from "lucide-react";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardFooter, CardHeader, CardTitle } from "@/components/ui/card";
import { Input } from "@/components/ui/input";
import { Badge } from "@/components/ui/badge";
import { Dialog, DialogContent, DialogHeader, DialogTitle, DialogTrigger } from "@/components/ui/dialog";
import { Tabs, TabsContent, TabsList, TabsTrigger } from "@/components/ui/tabs";
import { Textarea } from "@/components/ui/textarea";

// ---------- Datos demo ----------
const DEMO_CARS = [
  {
    id: "a1",
    title: "Toyota Hilux 2018",
    image: "https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?q=80&w=1600&auto=format&fit=crop",
    year: 2018,
    brand: "Toyota",
    model: "Hilux",
    kms: 95000,
    value: 19000000,
    location: "Santiago",
    details: ["4x4", "Doble cabina", "Diésel"],
    owner: { name: "Camilo R.", id: "u2" },
    createdAt: new Date("2025-08-10").toISOString(),
  },
  {
    id: "a2",
    title: "BMW 320i 2016",
    image: "https://images.unsplash.com/photo-1549921296-3a6b4a7b3e3f?q=80&w=1600&auto=format&fit=crop",
    year: 2016,
    brand: "BMW",
    model: "320i",
    kms: 78000,
    value: 16000000,
    location: "Vitacura",
    details: ["Turbo", "Piel", "Automático"],
    owner: { name: "Valentina P.", id: "u3" },
    createdAt: new Date("2025-09-01").toISOString(),
  },
  {
    id: "a3",
    title: "Suzuki Jimny 2021",
    image: "https://images.unsplash.com/photo-1593941707874-ef25b8b09254?q=80&w=1600&auto=format&fit=crop",
    year: 2021,
    brand: "Suzuki",
    model: "Jimny",
    kms: 32000,
    value: 17500000,
    location: "La Reina",
    details: ["4x4", "Manual", "Un dueño"],
    owner: { name: "Mario H.", id: "u4" },
    createdAt: new Date("2025-09-15").toISOString(),
  },
];

const demoUser = {
  id: "u1",
  name: "Usuario Demo",
  email: "demo@autoxauto.cl",
  phone: "+56 9 1234 5678",
  city: "Santiago",
  bio: "Me gustan los 4x4 y pickups.",
  type: "personal",
};

const initialMyCars = [
  {
    id: "m1",
    title: "Chevrolet Colorado 2017",
    image: "https://images.unsplash.com/photo-1541447271487-09612b3f49d8?q=80&w=1600&auto=format&fit=crop",
    year: 2017,
    brand: "Chevrolet",
    model: "Colorado",
    kms: 120000,
    value: 14500000,
    location: "Ñuñoa",
    details: ["4x4", "D/C", "Mecánico"],
    owner: { name: demoUser.name, id: demoUser.id },
    createdAt: new Date("2025-09-05").toISOString(),
  },
];

function useAuthMock() {
  const [user, setUser] = useState<any>(null);
  const login = (emailOrPhone: string, password: string) => {
    if (!emailOrPhone || !password) return;
    setUser({ ...demoUser, email: emailOrPhone.includes("@") ? emailOrPhone : demoUser.email });
  };
  const logout = () => setUser(null);
  const register = (payload: any) => setUser({ id: "u_new", ...payload });
  return { user, login, logout, register };
}

function CarCard({ car, onPass, onLike, onInterested }: any) {
  const x = useMotionValue(0);
  const handleDragEnd = (_: any, info: any) => {
    if (info.offset.x < -120) onPass?.(car);
    else if (info.offset.x > 120) onInterested?.(car);
  };
  return (
    <motion.div
      className="relative w-full max-w-md mx-auto"
      drag="x"
      style={{ x }}
      dragConstraints={{ left: 0, right: 0 }}
      onDragEnd={handleDragEnd}
      initial={{ y: 20, opacity: 0 }}
      animate={{ y: 0, opacity: 1 }}
      exit={{ opacity: 0, scale: 0.95 }}
    >
      <Card className="overflow-hidden rounded-2xl shadow-xl">
        <CardHeader className="p-3">
          <CardTitle className="text-xl flex items-center gap-2"><Car className="w-5 h-5"/>{car.title}</CardTitle>
          <div className="text-sm text-muted-foreground">{car.brand} • {car.model} • {car.year} • {car.kms.toLocaleString()} kms</div>
          <div className="text-sm"><Badge className="mr-2">CL$ {car.value.toLocaleString()}</Badge><span>{car.location}</span></div>
        </CardHeader>
        <CardContent className="p-0">
          <div className="aspect-[16/10] bg-muted overflow-hidden">
            <img src={car.image} alt={car.title} className="w-full h-full object-cover"/>
          </div>
          <div className="p-3 flex flex-wrap gap-2">
            {car.details.map((d: string) => (<Badge key={d} className="bg-slate-200 text-slate-800">{d}</Badge>))}
          </div>
        </CardContent>
        <CardFooter className="p-3 flex items-center justify-between gap-2">
          <Button variant="secondary" onClick={() => onPass?.(car)} className="flex-1"><X className="w-4 h-4 mr-1"/>Pasar</Button>
          <Button variant="outline" onClick={() => onLike?.(car)} className="flex-1"><Star className="w-4 h-4 mr-1"/>Favorito</Button>
          <Button onClick={() => onInterested?.(car)} className="flex-1"><Heart className="w-4 h-4 mr-1"/>Me interesa</Button>
        </CardFooter>
      </Card>
    </motion.div>
  );
}

function Filters({ filters, setFilters }: any) {
  return (
    <div className="grid grid-cols-1 md:grid-cols-6 gap-2">
      <Input placeholder="Marca" value={filters.brand}
        onChange={(e)=>setFilters((v:any)=>({...v, brand:e.target.value}))}/>
      <Input placeholder="Modelo" value={filters.model}
        onChange={(e)=>setFilters((v:any)=>({...v, model:e.target.value}))}/>
      <Input placeholder="Año desde" type="number" value={filters.yearFrom||""}
        onChange={(e)=>setFilters((v:any)=>({...v, yearFrom:e.target.value?Number(e.target.value):undefined}))}/>
      <Input placeholder="Año hasta" type="number" value={filters.yearTo||""}
        onChange={(e)=>setFilters((v:any)=>({...v, yearTo:e.target.value?Number(e.target.value):undefined}))}/>
      <Input placeholder="Valor máx (CL$)" type="number" value={filters.maxValue||""}
        onChange={(e)=>setFilters((v:any)=>({...v, maxValue:e.target.value?Number(e.target.value):undefined}))}/>
      <Input placeholder="Kms máx" type="number" value={filters.maxKms||""}
        onChange={(e)=>setFilters((v:any)=>({...v, maxKms:e.target.value?Number(e.target.value):undefined}))}/>
    </div>
  );
}

function NewOfferDialog({ onCreate }: any) {
  const [open, setOpen] = useState(false);
  const [form, setForm] = useState({ brand:"", model:"", year:"", kms:"", value:"", addCash:"No", getCash:"No", desc:"", image:"" });
  return (
    <Dialog onOpenChange={setOpen}>
      <DialogTrigger asChild>
        <Button><Upload className="w-4 h-4 mr-2"/>Subir oferta</Button>
      </DialogTrigger>
      <DialogContent className="max-w-2xl">
        <DialogHeader><DialogTitle>Nueva oferta de canje</DialogTitle></DialogHeader>
        <div className="grid grid-cols-1 md:grid-cols-2 gap-3">
          <Input placeholder="Marca" value={form.brand} onChange={e=>setForm(f=>({...f, brand:e.target.value}))}/>
          <Input placeholder="Modelo" value={form.model} onChange={e=>setForm(f=>({...f, model:e.target.value}))}/>
          <Input placeholder="Año" type="number" value={form.year} onChange={e=>setForm(f=>({...f, year:e.target.value}))}/>
          <Input placeholder="Kms" type="number" value={form.kms} onChange={e=>setForm(f=>({...f, kms:e.target.value}))}/>
          <Input placeholder="Valor de canje (CL$)" type="number" value={form.value} onChange={e=>setForm(f=>({...f, value:e.target.value}))}/>
          <div className="flex gap-2 items-center">
            <label className="text-sm">¿Ofreces diferencia en dinero?</label>
            <select className="border rounded p-2" value={form.addCash} onChange={e=>setForm(f=>({...f, addCash:e.target.value}))}>
              <option>No</option><option>Sí</option>
            </select>
          </div>
          <div className="flex gap-2 items-center">
            <label className="text-sm">¿Esperas recibir dinero?</label>
            <select className="border rounded p-2" value={form.getCash} onChange={e=>setForm(f=>({...f, getCash:e.target.value}))}>
              <option>No</option><option>Sí</option>
            </select>
          </div>
          <Input placeholder="URL imagen (provisorio)" value={form.image} onChange={e=>setForm(f=>({...f, image:e.target.value}))}/>
          <Textarea placeholder="Breve descripción" className="md:col-span-2" value={form.desc} onChange={e=>setForm(f=>({...f, desc:e.target.value}))}/>
        </div>
        <div className="flex justify-end mt-3">
          <Button onClick={()=>{
            const car = {
              id: Math.random().toString(36).slice(2),
              title: `${form.brand} ${form.model} ${form.year}`.trim(),
              image: form.image || "https://images.unsplash.com/photo-1541447271487-09612b3f49d8?q=80&w=1600&auto=format&fit=crop",
              year: Number(form.year) || 0,
              brand: form.brand, model: form.model,
              kms: Number(form.kms) || 0,
              value: Number(form.value) || 0,
              location: "Mi ciudad",
              details: [form.desc || ""].filter(Boolean),
              owner: { name: demoUser.name, id: demoUser.id },
              createdAt: new Date().toISOString(),
            };
            onCreate?.(car);
            setOpen(false);
          }}>Crear</Button>
        </div>
      </DialogContent>
    </Dialog>
  );
}

function InterestedFlow({ open, setOpen, myCars, targetCar, onSubmit }: any) {
  const [selected, setSelected] = useState(myCars[0]?.id || null);
  const [moneyDelta, setMoneyDelta] = useState("ninguna");
  return (
    <Dialog open={open} onOpenChange={setOpen}>
      <DialogContent className="max-w-xl">
        <DialogHeader><DialogTitle>Propuesta de canje</DialogTitle></DialogHeader>
        <div className="space-y-3">
          <div className="text-sm">Vas a ofertar por: <b>{targetCar?.title}</b></div>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-2">
            <div>
              <div className="text-sm font-medium mb-1">Elige uno de tus autos:</div>
              <select className="w-full border rounded p-2" value={selected ?? ""} onChange={e=>setSelected(e.target.value)}>
                {myCars.map((c:any) => <option key={c.id} value={c.id}>{c.title}</option>)}
              </select>
            </div>
            <div>
              <div className="text-sm font-medium mb-1">¿Diferencia en dinero?</div>
              <select className="w-full border rounded p-2" value={moneyDelta} onChange={e=>setMoneyDelta(e.target.value)}>
                <option value="ninguna">Ninguna</option>
                <option value="agrego">Agrego dinero</option>
                <option value="recibo">Espero recibir dinero</option>
              </select>
            </div>
          </div>
          <div className="flex justify-end">
            <Button onClick={()=> onSubmit?.({ myCarId: selected, moneyDelta }) }>Enviar propuesta</Button>
          </div>
        </div>
      </DialogContent>
    </Dialog>
  );
}

export default function CarSwapApp(){
  const { user, login, logout, register } = useAuthMock();

  const [cars, setCars] = useState<any[]>(DEMO_CARS);
  const [myCars, setMyCars] = useState<any[]>(initialMyCars);
  const [favorites, setFavorites] = useState<string[]>([]);
  const [proposals, setProposals] = useState<any[]>([]);
  const [matches, setMatches] = useState<any[]>([]);

  const [filters, setFilters] = useState<any>({ brand:"", model:"", yearFrom: undefined, yearTo: undefined, maxValue: undefined, maxKms: undefined });
  const [query, setQuery] = useState("");

  const [queueIndex, setQueueIndex] = useState(0);
  const [showInterested, setShowInterested] = useState(false);
  const [interestedTarget, setInterestedTarget] = useState<any>(null);

  const filtered = useMemo(()=>{
    return cars
      .filter(c => !filters.brand || c.brand.toLowerCase().includes(filters.brand.toLowerCase()))
      .filter(c => !filters.model || c.model.toLowerCase().includes(filters.model.toLowerCase()))
      .filter(c => !filters.yearFrom || c.year >= filters.yearFrom)
      .filter(c => !filters.yearTo || c.year <= filters.yearTo)
      .filter(c => !filters.maxValue || c.value <= filters.maxValue)
      .filter(c => !filters.maxKms || c.kms <= filters.maxKms)
      .filter(c => !query || `${c.brand} ${c.model} ${c.title}`.toLowerCase().includes(query.toLowerCase()))
      .sort((a,b)=> (new Date(b.createdAt).getTime()) - (new Date(a.createdAt).getTime()));
  }, [cars, filters, query]);

  const currentCar = filtered[queueIndex];

  const requireLogin = () => {
    if (!user) {
      alert("Debes iniciar sesión para usar esta acción.");
      return false;
    }
    return true;
  };

  const handlePass = () => {
    setQueueIndex(i => Math.min(i+1, Math.max(filtered.length-1, 0)));
  };

  const handleLike = (car:any) => {
    if (!requireLogin()) return;
    setFavorites(prev => prev.includes(car.id) ? prev : [...prev, car.id]);
    setQueueIndex(i => Math.min(i+1, Math.max(filtered.length-1, 0)));
  };

  const handleInterested = (car:any) => {
    if (!requireLogin()) return;
    setInterestedTarget(car);
    setShowInterested(true);
  };

  const submitInterested = ({ myCarId, moneyDelta }: any) => {
    const newProposal = { targetId: interestedTarget.id, myCarId, moneyDelta, date: new Date().toISOString() };
    setProposals(p => [newProposal, ...p]);
    if (Math.random() > 0.5) {
      setMatches(m => [{ carA: interestedTarget.id, carB: myCarId, date: new Date().toISOString() }, ...m]);
    }
    setShowInterested(false);
    setInterestedTarget(null);
    setQueueIndex(i => Math.min(i+1, Math.max(filtered.length-1, 0)));
  };

  const addOffer = (car:any) => {
    setMyCars(prev => [car, ...prev]);
    setCars(prev => [car, ...prev]);
  };

  return (
    <div className="min-h-screen bg-gradient-to-b from-white to-slate-50">
      <header className="sticky top-0 z-20 bg-white/80 backdrop-blur border-b">
        <div className="max-w-6xl mx-auto px-4 py-3 flex items-center justify-between">
          <div className="text-2xl font-semibold tracking-tight">autoXauto <span className="text-slate-400">/</span> autoPorAuto</div>
          <div className="flex items-center gap-2">
            <Input placeholder="Buscar (marca, modelo...)" value={query} onChange={e=>setQuery(e.target.value)} className="w-56"/>
            {user ? (
              <Button variant="outline" onClick={logout}><LogIn className="w-4 h-4 mr-1 rotate-180"/>Salir</Button>
            ) : (
              <>
                <Dialog>
                  <DialogTrigger asChild><Button variant="outline"><LogIn className="w-4 h-4 mr-1"/>Ingresar</Button></DialogTrigger>
                  <DialogContent>
                    <DialogHeader><DialogTitle>Ingresar</DialogTitle></DialogHeader>
                    <div className="grid gap-2">
                      <Input placeholder="E-mail o teléfono" id="login_id"/>
                      <Input placeholder="Contraseña" id="login_pw" type="password"/>
                      <Button onClick={()=>{
                        const id = (document.getElementById('login_id') as HTMLInputElement).value;
                        const pw = (document.getElementById('login_pw') as HTMLInputElement).value;
                        login(id, pw);
                      }}>Entrar</Button>
                    </div>
                  </DialogContent>
                </Dialog>
                <Dialog>
                  <DialogTrigger asChild><Button><UserPlus className="w-4 h-4 mr-1"/>Crear cuenta</Button></DialogTrigger>
                  <DialogContent>
                    <DialogHeader><DialogTitle>Crear cuenta</DialogTitle></DialogHeader>
                    <div className="grid gap-2">
                      <Input placeholder="Nombre" id="reg_name"/>
                      <Input placeholder="E-mail" id="reg_email"/>
                      <Input placeholder="Teléfono" id="reg_phone"/>
                      <Input placeholder="Ciudad" id="reg_city"/>
                      <Textarea placeholder="Breve descripción" id="reg_bio"/>
                      <Input placeholder="Contraseña" id="reg_pw" type="password"/>
                      <Button onClick={()=>{
                        const payload = {
                          name: (document.getElementById('reg_name') as HTMLInputElement).value,
                          email: (document.getElementById('reg_email') as HTMLInputElement).value,
                          phone: (document.getElementById('reg_phone') as HTMLInputElement).value,
                          city: (document.getElementById('reg_city') as HTMLInputElement).value,
                          bio: (document.getElementById('reg_bio') as HTMLTextAreaElement).value,
                          type: 'personal'
                        };
                        register(payload);
                      }}>Registrarme</Button>
                    </div>
                  </DialogContent>
                </Dialog>
              </>
            )}
          </div>
        </div>
      </header>

      <main className="max-w-6xl mx-auto px-4 py-6 space-y-8">
        <Tabs defaultValue="galeria" className="w-full">
          <TabsList className="grid grid-cols-2 md:grid-cols-6 w-full gap-1">
            <TabsTrigger value="galeria">Galería</TabsTrigger>
            <TabsTrigger value="misofertas">Mis ofertas</TabsTrigger>
            <TabsTrigger value="favoritos">Favoritos</TabsTrigger>
            <TabsTrigger value="propuestas">Propuestas</TabsTrigger>
            <TabsTrigger value="recibidas">Ofertas recibidas</TabsTrigger>
            <TabsTrigger value="matches">Matches</TabsTrigger>
          </TabsList>

          <TabsContent value="galeria" className="space-y-4">
            <div className="flex items-center justify-between gap-3">
              <div className="flex items-center gap-2 text-sm text-slate-600"><Filter className="w-4 h-4"/> Filtros</div>
              <div className="flex items-center gap-2">
                {user && <NewOfferDialog onCreate={addOffer}/>}
              </div>
            </div>
            <Filters filters={filters} setFilters={setFilters}/>
            <div className="grid place-items-center">
              {currentCar ? (
                <AnimatePresence mode="wait">
                  <CarCard key={currentCar.id}
                    car={currentCar}
                    onPass={handlePass}
                    onLike={handleLike}
                    onInterested={handleInterested}
                  />
                  <div className="mt-3 text-sm text-slate-600">{queueIndex+1} / {filtered.length} publicaciones</div>
                </AnimatePresence>
              ) : (
                <div className="text-center text-slate-500">No hay publicaciones que coincidan con tus filtros.</div>
              )}
            </div>
          </TabsContent>

          <TabsContent value="misofertas">
            <div className="flex items-center justify-between mb-3">
              <div className="text-lg font-medium">Tus ofertas de canje</div>
              {user && <NewOfferDialog onCreate={addOffer}/>}
            </div>
            <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-4">
              {myCars.map(c => (
                <Card key={c.id} className="overflow-hidden">
                  <img src={c.image} alt={c.title} className="w-full aspect-[16/10] object-cover"/>
                  <div className="p-3">
                    <div className="font-medium">{c.title}</div>
                    <div className="text-sm text-muted-foreground">{c.brand} • {c.model} • {c.year} • {c.kms.toLocaleString()} kms</div>
                    <Badge className="mt-2">CL$ {c.value.toLocaleString()}</Badge>
                  </div>
                </Card>
              ))}
            </div>
          </TabsContent>

          <TabsContent value="favoritos">
            <div className="text-lg font-medium mb-3">Tus favoritos</div>
            <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-4">
              {cars.filter(c => favorites.includes(c.id)).map(c => (
                <Card key={c.id} className="overflow-hidden">
                  <img src={c.image} alt={c.title} className="w-full aspect-[16/10] object-cover"/>
                  <div className="p-3">
                    <div className="font-medium">{c.title}</div>
                    <div className="text-sm text-muted-foreground">{c.brand} • {c.model} • {c.year}</div>
                  </div>
                </Card>
              ))}
            </div>
          </TabsContent>

          <TabsContent value="propuestas">
            <div className="text-lg font-medium mb-3">Tus propuestas de canje</div>
            <div className="space-y-3">
              {proposals.map((p, idx) => {
                const target = cars.find(c => c.id === p.targetId);
                const mine = myCars.find(c => c.id === p.myCarId);
                return (
                  <Card key={idx} className="overflow-hidden">
                    <div className="grid md:grid-cols-2">
                      <div className="p-3">
                        <div className="text-sm text-slate-500">Objetivo</div>
                        <div className="font-medium">{target?.title}</div>
                      </div>
                      <div className="p-3 border-t md:border-t-0 md:border-l">
                        <div className="text-sm text-slate-500">Tu oferta</div>
                        <div className="font-medium">{mine?.title}</div>
                        <div className="text-sm mt-1">Diferencia en dinero: <b>{p.moneyDelta}</b></div>
                        <div className="text-xs text-slate-500 mt-1">{new Date(p.date).toLocaleString()}</div>
                      </div>
                    </div>
                  </Card>
                )
              })}
            </div>
          </TabsContent>

          <TabsContent value="recibidas">
            <div className="text-lg font-medium mb-2">Ofertas recibidas</div>
            <div className="text-slate-500 text-sm">Simulación: agrega lógica de backend para poblarla.</div>
          </TabsContent>

          <TabsContent value="matches">
            <div className="text-lg font-medium mb-3">Tus matches</div>
            <div className="space-y-3">
              {matches.map((m, idx) => {
                const A = cars.find(c => c.id === m.carA) || myCars.find(c => c.id === m.carA);
                const B = cars.find(c => c.id === m.carB) || myCars.find(c => c.id === m.carB);
                return (
                  <Card key={idx} className="overflow-hidden p-3">
                    <div className="text-sm text-slate-500">{new Date(m.date).toLocaleString()}</div>
                    <div className="font-medium">{A?.title} ↔ {B?.title}</div>
                    <div className="text-xs text-slate-500">Abre un chat aquí en una siguiente versión (backend).</div>
                  </Card>
                )
              })}
            </div>
          </TabsContent>
        </Tabs>

        <InterestedFlow open={showInterested} setOpen={setShowInterested} myCars={myCars} targetCar={interestedTarget} onSubmit={submitInterested} />
      </main>
    </div>
  );
}
