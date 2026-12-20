import { useState, useEffect } from 'react';
import { useAuth } from '@/hooks/useAuth';
import { useNavigate } from 'react-router-dom';
import { supabase } from '@/integrations/supabase/client';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card';
import { Badge } from '@/components/ui/badge';
import { 
  Car, 
  Search, 
  Filter, 
  MapPin, 
  Star, 
  Fuel, 
  Users,
  Settings,
  Calendar,
  Zap,
  Shield,
  Award,
  TrendingUp,
  Plus,
  User,
  LogOut
} from 'lucide-react';
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuSeparator,
  DropdownMenuTrigger,
} from "@/components/ui/dropdown-menu";

interface CarListing {
  id: string;
  name: string;
  brand: string;
  model: string;
  year: number;
  fuel_type: string;
  transmission: string;
  seats: number;
  price_per_day: number;
  location: string;
  average_rating: number;
  total_bookings: number;
  is_available: boolean;
  owner: {
    full_name: string;
    average_rating: number;
    is_verified: boolean;
  };
  car_images: {
    image_url: string;
    is_primary: boolean;
  }[];
}

const Index = () => {
  const { user, loading: authLoading, signOut } = useAuth();
  const navigate = useNavigate();
  const [cars, setCars] = useState<CarListing[]>([]);
  const [loading, setLoading] = useState(true);
  const [searchQuery, setSearchQuery] = useState('');
  const [selectedFilters, setSelectedFilters] = useState({
    fuel_type: '',
    transmission: '',
    seats: '',
    price_range: ''
  });

  useEffect(() => {
    fetchCars();
  }, []);

  const fetchCars = async () => {
    try {
      setLoading(true);
      const { data, error } = await supabase
        .from('cars')
        .select(`
          *,
          owner:profiles(full_name, average_rating, is_verified),
          car_images(image_url, is_primary)
        `)
        .eq('is_available', true)
        .order('created_at', { ascending: false });

      if (error) throw error;
      setCars(data || []);
    } catch (error) {
      console.error('Error fetching cars:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleSignOut = async () => {
    await signOut();
    navigate('/');
  };

  const getCarImage = (car: CarListing) => {
    const primaryImage = car.car_images?.find(img => img.is_primary);
    return primaryImage?.image_url || car.car_images?.[0]?.image_url || '/placeholder.svg';
  };

  const filteredCars = cars.filter(car => {
    const matchesSearch = car.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
      car.brand.toLowerCase().includes(searchQuery.toLowerCase()) ||
      car.model.toLowerCase().includes(searchQuery.toLowerCase()) ||
      car.location.toLowerCase().includes(searchQuery.toLowerCase());

    const matchesFilters = 
      (!selectedFilters.fuel_type || car.fuel_type === selectedFilters.fuel_type) &&
      (!selectedFilters.transmission || car.transmission === selectedFilters.transmission) &&
      (!selectedFilters.seats || car.seats.toString() === selectedFilters.seats);

    return matchesSearch && matchesFilters;
  });

  if (authLoading) {
    return (
      <div className="min-h-screen animated-bg flex items-center justify-center">
        <div className="neon-spinner" />
      </div>
    );
  }

  return (
    <div className="min-h-screen animated-bg">
      {/* Navigation */}
      <nav className="border-b border-primary/20 bg-card/80 backdrop-blur-lg sticky top-0 z-50">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex justify-between items-center h-16">
            {/* Logo */}
            <div className="flex items-center gap-3">
              <div className="w-10 h-10 bg-gradient-to-r from-primary to-accent rounded-lg flex items-center justify-center neon-glow">
                <Car className="h-6 w-6 text-primary-foreground" />
              </div>
              <div>
                <h1 className="text-xl font-bold gradient-text">AutoX</h1>
                <p className="text-xs text-muted-foreground">Neon City</p>
              </div>
            </div>

            {/* Actions */}
            <div className="flex items-center gap-4">
              {user ? (
                <>
                  <Button 
                    variant="ghost-neon" 
                    onClick={() => navigate('/dashboard')}
                  >
                    <Settings className="h-4 w-4 mr-2" />
                    Dashboard
                  </Button>
                  <DropdownMenu>
                    <DropdownMenuTrigger asChild>
                      <Button variant="ghost" size="icon" className="rounded-full">
                        <User className="h-4 w-4" />
                      </Button>
                    </DropdownMenuTrigger>
                    <DropdownMenuContent align="end" className="glass-card">
                      <DropdownMenuItem onClick={() => navigate('/dashboard')}>
                        <Settings className="h-4 w-4 mr-2" />
                        Dashboard
                      </DropdownMenuItem>
                      <DropdownMenuSeparator />
                      <DropdownMenuItem onClick={handleSignOut}>
                        <LogOut className="h-4 w-4 mr-2" />
                        Sign Out
                      </DropdownMenuItem>
                    </DropdownMenuContent>
                  </DropdownMenu>
                </>
              ) : (
                <Button 
                  variant="hero" 
                  onClick={() => navigate('/auth')}
                >
                  <Zap className="h-4 w-4 mr-2" />
                  Join AutoX
                </Button>
              )}
            </div>
          </div>
        </div>
      </nav>

      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        {/* Hero Section */}
        {!user && (
          <div className="text-center py-16 space-y-8">
            <div className="space-y-4">
              <h1 className="text-5xl md:text-7xl font-bold gradient-text animate-slide-up">
                AutoX
              </h1>
              <p className="text-xl md:text-2xl text-muted-foreground max-w-2xl mx-auto">
                The future of peer-to-peer car rental. Share rides, earn credits, unlock the neon city.
              </p>
            </div>

            <div className="flex flex-col sm:flex-row gap-4 justify-center items-center">
              <Button 
                variant="hero" 
                size="xl" 
                onClick={() => navigate('/auth')}
                className="animate-pulse-glow"
              >
                <Zap className="h-5 w-5 mr-2" />
                Start Your Journey
              </Button>
              <Button variant="ghost-neon" size="xl">
                <MapPin className="h-5 w-5 mr-2" />
                Explore Cars
              </Button>
            </div>

            {/* Features */}
            <div className="grid grid-cols-1 md:grid-cols-3 gap-8 mt-16">
              <Card className="glass-card border-primary/20 text-center">
                <CardHeader>
                  <Shield className="h-8 w-8 text-primary mx-auto mb-2" />
                  <CardTitle>Verified Community</CardTitle>
                </CardHeader>
                <CardContent>
                  <CardDescription>
                    Every user is verified. Smart contracts ensure secure transactions.
                  </CardDescription>
                </CardContent>
              </Card>

              <Card className="glass-card border-accent/20 text-center">
                <CardHeader>
                  <Zap className="h-8 w-8 text-accent mx-auto mb-2" />
                  <CardTitle>Instant Booking</CardTitle>
                </CardHeader>
                <CardContent>
                  <CardDescription>
                    Book cars instantly. Digital keys unlock automatically.
                  </CardDescription>
                </CardContent>
              </Card>

              <Card className="glass-card border-warning/20 text-center">
                <CardHeader>
                  <Award className="h-8 w-8 text-warning mx-auto mb-2" />
                  <CardTitle>Earn RidePoints</CardTitle>
                </CardHeader>
                <CardContent>
                  <CardDescription>
                    Unlock badges, get rewards, and become a trusted community member.
                  </CardDescription>
                </CardContent>
              </Card>
            </div>
          </div>
        )}

        {/* Search and Filters */}
        <div className="space-y-6">
          <div className="flex flex-col md:flex-row gap-4">
            <div className="flex-1">
              <div className="relative">
                <Search className="absolute left-3 top-1/2 transform -translate-y-1/2 h-4 w-4 text-muted-foreground" />
                <Input
                  placeholder="Search by car, brand, or location..."
                  value={searchQuery}
                  onChange={(e) => setSearchQuery(e.target.value)}
                  className="pl-10 bg-background/50 border-primary/30 focus:border-primary"
                />
              </div>
            </div>
            <Button variant="ghost-neon" className="w-fit">
              <Filter className="h-4 w-4 mr-2" />
              Filters
            </Button>
          </div>

          {/* Quick Stats */}
          <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
            <Card className="glass-card border-primary/20 text-center">
              <CardContent className="p-4">
                <div className="text-2xl font-bold text-primary">{cars.length}</div>
                <p className="text-sm text-muted-foreground">Available Cars</p>
              </CardContent>
            </Card>
            <Card className="glass-card border-accent/20 text-center">
              <CardContent className="p-4">
                <div className="text-2xl font-bold text-accent">12</div>
                <p className="text-sm text-muted-foreground">Cities</p>
              </CardContent>
            </Card>
            <Card className="glass-card border-warning/20 text-center">
              <CardContent className="p-4">
                <div className="text-2xl font-bold text-warning">24/7</div>
                <p className="text-sm text-muted-foreground">Support</p>
              </CardContent>
            </Card>
            <Card className="glass-card border-success/20 text-center">
              <CardContent className="p-4">
                <div className="text-2xl font-bold text-success">4.8⭐</div>
                <p className="text-sm text-muted-foreground">Rating</p>
              </CardContent>
            </Card>
          </div>
        </div>

        {/* Cars Grid */}
        <div className="mt-12">
          <div className="flex items-center justify-between mb-6">
            <h2 className="text-2xl font-bold">
              {searchQuery ? `Search Results (${filteredCars.length})` : 'Available Cars'}
            </h2>
            <Button variant="ghost-neon" size="sm">
              <TrendingUp className="h-4 w-4 mr-2" />
              Sort by Popular
            </Button>
          </div>

          {loading ? (
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
              {[...Array(6)].map((_, i) => (
                <Card key={i} className="glass-card animate-pulse">
                  <div className="h-48 bg-muted rounded-t-lg" />
                  <CardContent className="p-4 space-y-3">
                    <div className="h-4 bg-muted rounded w-3/4" />
                    <div className="h-3 bg-muted rounded w-1/2" />
                    <div className="h-8 bg-muted rounded" />
                  </CardContent>
                </Card>
              ))}
            </div>
          ) : filteredCars.length === 0 ? (
            <div className="text-center py-16">
              <Car className="h-16 w-16 text-muted-foreground mx-auto mb-4" />
              <h3 className="text-xl font-semibold mb-2">No cars found</h3>
              <p className="text-muted-foreground mb-6">
                {searchQuery 
                  ? "Try adjusting your search or filters" 
                  : "Be the first to list a car in your area"}
              </p>
              {user && (
                <Button variant="hero" onClick={() => navigate('/add-car')}>
                  <Plus className="h-4 w-4 mr-2" />
                  List Your Car
                </Button>
              )}
            </div>
          ) : (
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
              {filteredCars.map((car) => (
                <Card 
                  key={car.id} 
                  className="glass-card border-primary/20 hover:border-primary/40 transition-all duration-300 hover:shadow-glow group cursor-pointer"
                >
                  <div className="relative overflow-hidden rounded-t-lg">
                    <img
                      src={getCarImage(car)}
                      alt={car.name}
                      className="w-full h-48 object-cover group-hover:scale-105 transition-transform duration-300"
                    />
                    <div className="absolute top-3 left-3">
                      <Badge className="bg-accent text-accent-foreground">
                        {car.fuel_type}
                      </Badge>
                    </div>
                    <div className="absolute top-3 right-3">
                      <Badge variant="secondary" className="bg-background/80">
                        <Users className="h-3 w-3 mr-1" />
                        {car.seats}
                      </Badge>
                    </div>
                  </div>

                  <CardContent className="p-4 space-y-3">
                    <div>
                      <h3 className="font-semibold text-lg group-hover:text-primary transition-colors">
                        {car.name}
                      </h3>
                      <p className="text-muted-foreground text-sm">
                        {car.brand} {car.model} ({car.year})
                      </p>
                    </div>

                    <div className="flex items-center gap-4 text-sm text-muted-foreground">
                      <div className="flex items-center gap-1">
                        <MapPin className="h-3 w-3" />
                        {car.location}
                      </div>
                      <div className="flex items-center gap-1">
                        <Star className="h-3 w-3 fill-accent text-accent" />
                        {car.average_rating.toFixed(1)}
                      </div>
                    </div>

                    <div className="flex items-center justify-between">
                      <div>
                        <span className="text-2xl font-bold text-primary">
                          ${car.price_per_day}
                        </span>
                        <span className="text-muted-foreground text-sm">/day</span>
                      </div>
                      <div className="flex items-center gap-2">
                        {car.owner.is_verified && (
                          <Badge variant="outline" className="border-accent text-accent">
                            <Shield className="h-3 w-3 mr-1" />
                            Verified
                          </Badge>
                        )}
                      </div>
                    </div>

                    <div className="pt-2">
                      <Button 
                        variant="neon" 
                        className="w-full"
                        disabled={!user}
                      >
                        {user ? (
                          <>
                            <Calendar className="h-4 w-4 mr-2" />
                            Book Now
                          </>
                        ) : (
                          <>
                            <Zap className="h-4 w-4 mr-2" />
                            Sign in to Book
                          </>
                        )}
                      </Button>
                    </div>
                  </CardContent>
                </Card>
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default Index;
