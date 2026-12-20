import { useState, useEffect } from 'react';
import { useAuth } from '@/hooks/useAuth';
import { useNavigate } from 'react-router-dom';
import { supabase } from '@/integrations/supabase/client';
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { Badge } from '@/components/ui/badge';
import { 
  Car, 
  Calendar, 
  DollarSign, 
  Star, 
  Award, 
  Settings,
  Plus,
  TrendingUp,
  Clock,
  MapPin,
  Search,
  Users,
  Shield,
  Fuel
} from 'lucide-react';

interface DashboardStats {
  totalEarnings: number;
  totalRides: number;
  totalRentals: number;
  averageRating: number;
  ridePoints: number;
}

interface UserCar {
  id: string;
  name: string;
  brand: string;
  model: string;
  year: number;
  price_per_day: number;
  total_bookings: number;
  average_rating: number;
  is_available: boolean;
}

interface Booking {
  id: string;
  start_date: string;
  end_date: string;
  total_amount: number;
  status: string;
  car: {
    name: string;
    brand: string;
    model: string;
  };
}

interface AvailableCar {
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

const Dashboard = () => {
  const { user } = useAuth();
  const navigate = useNavigate();
  const [activeTab, setActiveTab] = useState('browse');
  const [stats, setStats] = useState<DashboardStats>({
    totalEarnings: 0,
    totalRides: 0,
    totalRentals: 0,
    averageRating: 0,
    ridePoints: 0
  });
  const [userCars, setUserCars] = useState<UserCar[]>([]);
  const [recentBookings, setRecentBookings] = useState<Booking[]>([]);
  const [availableCars, setAvailableCars] = useState<AvailableCar[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (user) {
      fetchDashboardData();
    }
  }, [user]);

  const fetchDashboardData = async () => {
    try {
      setLoading(true);

      // Fetch user profile for stats
      const { data: profile } = await supabase
        .from('profiles')
        .select('*')
        .eq('id', user?.id)
        .single();

      if (profile) {
        setStats({
          totalEarnings: 0, // Will be calculated from payments
          totalRides: profile.total_rides || 0,
          totalRentals: profile.total_rentals || 0,
          averageRating: profile.average_rating || 0,
          ridePoints: profile.ride_points || 0
        });
      }

      // Fetch user's cars
      const { data: cars } = await supabase
        .from('cars')
        .select('*')
        .eq('owner_id', user?.id)
        .order('created_at', { ascending: false });

      setUserCars(cars || []);

      // Fetch recent bookings (both as owner and renter)
      const { data: bookings } = await supabase
        .from('bookings')
        .select(`
          *,
          car:cars(name, brand, model)
        `)
        .or(`renter_id.eq.${user?.id},owner_id.eq.${user?.id}`)
        .order('created_at', { ascending: false })
        .limit(5);

      setRecentBookings(bookings || []);

      // Fetch available cars for browsing (exclude user's own cars)
      const { data: availableCarsData } = await supabase
        .from('cars')
        .select(`
          *,
          owner:profiles(full_name, average_rating, is_verified),
          car_images(image_url, is_primary)
        `)
        .eq('is_available', true)
        .neq('owner_id', user?.id)
        .order('created_at', { ascending: false });

      setAvailableCars(availableCarsData || []);

    } catch (error) {
      console.error('Error fetching dashboard data:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="min-h-screen animated-bg flex items-center justify-center">
        <div className="neon-spinner" />
      </div>
    );
  }

  return (
    <div className="min-h-screen animated-bg p-6">
      <div className="max-w-7xl mx-auto space-y-8">
        {/* Header */}
        <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
          <div>
            <h1 className="text-3xl font-bold gradient-text">Dashboard</h1>
            <p className="text-muted-foreground mt-1">
              Welcome back, manage your automotive empire
            </p>
          </div>
          <Button variant="hero" size="lg" className="w-fit" onClick={() => navigate('/add-car')}>
            <Plus className="h-4 w-4" />
            Add New Car
          </Button>
        </div>

        {/* Stats Cards */}
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-5 gap-6">
          <Card className="glass-card border-accent/20">
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium text-muted-foreground">
                Total Earnings
              </CardTitle>
              <DollarSign className="h-4 w-4 text-accent" />
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold text-accent">
                ${stats.totalEarnings.toLocaleString()}
              </div>
              <p className="text-xs text-muted-foreground">
                <TrendingUp className="h-3 w-3 inline mr-1" />
                +12.5% from last month
              </p>
            </CardContent>
          </Card>

          <Card className="glass-card border-primary/20">
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium text-muted-foreground">
                RidePoints
              </CardTitle>
              <Award className="h-4 w-4 text-primary" />
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold text-primary">
                {stats.ridePoints.toLocaleString()}
              </div>
              <p className="text-xs text-muted-foreground">
                Unlock premium badges
              </p>
            </CardContent>
          </Card>

          <Card className="glass-card border-secondary/20">
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium text-muted-foreground">
                Total Rides
              </CardTitle>
              <Car className="h-4 w-4 text-secondary" />
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">
                {stats.totalRides}
              </div>
              <p className="text-xs text-muted-foreground">
                As renter
              </p>
            </CardContent>
          </Card>

          <Card className="glass-card border-warning/20">
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium text-muted-foreground">
                Total Rentals
              </CardTitle>
              <Calendar className="h-4 w-4 text-warning" />
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold text-warning">
                {stats.totalRentals}
              </div>
              <p className="text-xs text-muted-foreground">
                As owner
              </p>
            </CardContent>
          </Card>

          <Card className="glass-card border-accent/20">
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium text-muted-foreground">
                Rating
              </CardTitle>
              <Star className="h-4 w-4 text-accent" />
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold text-accent">
                {stats.averageRating.toFixed(1)}
              </div>
              <div className="flex">
                {[1, 2, 3, 4, 5].map((star) => (
                  <Star
                    key={star}
                    className={`h-3 w-3 ${
                      star <= stats.averageRating 
                        ? 'fill-accent text-accent' 
                        : 'text-muted-foreground'
                    }`}
                  />
                ))}
              </div>
            </CardContent>
          </Card>
        </div>

        {/* Main Content Tabs */}
        <Tabs value={activeTab} onValueChange={setActiveTab} className="space-y-6">
          <TabsList className="grid w-full grid-cols-4 bg-card/50 border border-primary/20">
            <TabsTrigger 
              value="browse" 
              className="data-[state=active]:bg-warning data-[state=active]:text-warning-foreground"
            >
              <Search className="h-4 w-4 mr-2" />
              Browse Cars
            </TabsTrigger>
            <TabsTrigger 
              value="owner" 
              className="data-[state=active]:bg-primary data-[state=active]:text-primary-foreground"
            >
              <Car className="h-4 w-4 mr-2" />
              My Cars
            </TabsTrigger>
            <TabsTrigger 
              value="renter" 
              className="data-[state=active]:bg-accent data-[state=active]:text-accent-foreground"
            >
              <Calendar className="h-4 w-4 mr-2" />
              My Bookings
            </TabsTrigger>
            <TabsTrigger 
              value="settings"
              className="data-[state=active]:bg-secondary data-[state=active]:text-secondary-foreground"
            >
              <Settings className="h-4 w-4 mr-2" />
              Settings
            </TabsTrigger>
          </TabsList>

          <TabsContent value="browse" className="space-y-6">
            {/* Browse Available Cars */}
            <Card className="glass-card">
              <CardHeader>
                <CardTitle className="flex items-center gap-2">
                  <Search className="h-5 w-5 text-warning" />
                  Available Cars ({availableCars.length})
                </CardTitle>
                <CardDescription>
                  Find and rent cars from other users
                </CardDescription>
              </CardHeader>
              <CardContent>
                {availableCars.length === 0 ? (
                  <div className="text-center py-12">
                    <Car className="h-12 w-12 text-muted-foreground mx-auto mb-4" />
                    <h3 className="text-lg font-semibold mb-2">No cars available</h3>
                    <p className="text-muted-foreground">
                      Check back later or explore cars in other areas
                    </p>
                  </div>
                ) : (
                  <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
                    {availableCars.map((car) => (
                      <Card key={car.id} className="border-warning/20 hover:border-warning/40 transition-colors">
                        <div className="relative overflow-hidden rounded-t-lg">
                          <img
                            src={car.car_images?.find(img => img.is_primary)?.image_url || car.car_images?.[0]?.image_url || '/placeholder.svg'}
                            alt={car.name}
                            className="w-full h-32 object-cover"
                          />
                          <div className="absolute top-2 left-2">
                            <Badge className="bg-warning text-warning-foreground text-xs">
                              {car.fuel_type}
                            </Badge>
                          </div>
                          <div className="absolute top-2 right-2">
                            <Badge variant="secondary" className="bg-background/80 text-xs">
                              <Users className="h-3 w-3 mr-1" />
                              {car.seats}
                            </Badge>
                          </div>
                        </div>
                        <CardHeader className="pb-2">
                          <div className="flex items-start justify-between">
                            <div>
                              <CardTitle className="text-base">{car.name}</CardTitle>
                              <CardDescription className="text-sm">
                                {car.brand} {car.model} ({car.year})
                              </CardDescription>
                            </div>
                          </div>
                        </CardHeader>
                        <CardContent className="pt-0">
                          <div className="space-y-2">
                            <div className="flex items-center gap-2 text-sm text-muted-foreground">
                              <MapPin className="h-3 w-3" />
                              {car.location}
                            </div>
                            <div className="flex items-center justify-between">
                              <div className="flex items-center gap-1">
                                <Star className="h-3 w-3 fill-accent text-accent" />
                                <span className="text-sm">{car.average_rating.toFixed(1)}</span>
                              </div>
                              {car.owner.is_verified && (
                                <Badge variant="outline" className="border-accent text-accent text-xs">
                                  <Shield className="h-3 w-3 mr-1" />
                                  Verified
                                </Badge>
                              )}
                            </div>
                            <div className="flex items-center justify-between pt-2">
                              <div>
                                <span className="text-lg font-bold text-warning">
                                  ${car.price_per_day}
                                </span>
                                <span className="text-muted-foreground text-sm">/day</span>
                              </div>
                              <Button variant="neon" size="sm">
                                <Calendar className="h-3 w-3 mr-1" />
                                Book
                              </Button>
                            </div>
                          </div>
                        </CardContent>
                      </Card>
                    ))}
                  </div>
                )}
              </CardContent>
            </Card>
          </TabsContent>

          <TabsContent value="owner" className="space-y-6">
            {/* My Cars */}
            <Card className="glass-card">
              <CardHeader>
                <CardTitle className="flex items-center gap-2">
                  <Car className="h-5 w-5 text-primary" />
                  My Cars ({userCars.length})
                </CardTitle>
                <CardDescription>
                  Manage your fleet and track performance
                </CardDescription>
              </CardHeader>
              <CardContent>
                {userCars.length === 0 ? (
                  <div className="text-center py-12">
                    <Car className="h-12 w-12 text-muted-foreground mx-auto mb-4" />
                    <h3 className="text-lg font-semibold mb-2">No cars listed yet</h3>
                    <p className="text-muted-foreground mb-4">
                      Start earning by listing your first car
                    </p>
                    <Button variant="hero" onClick={() => navigate('/add-car')}>
                      <Plus className="h-4 w-4 mr-2" />
                      List Your Car
                    </Button>
                  </div>
                ) : (
                  <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
                    {userCars.map((car) => (
                      <Card key={car.id} className="border-primary/20 hover:border-primary/40 transition-colors">
                        <CardHeader className="pb-3">
                          <div className="flex items-start justify-between">
                            <div>
                              <CardTitle className="text-lg">{car.name}</CardTitle>
                              <CardDescription>
                                {car.brand} {car.model} ({car.year})
                              </CardDescription>
                            </div>
                            <Badge 
                              variant={car.is_available ? "default" : "secondary"}
                              className={car.is_available ? "bg-accent" : ""}
                            >
                              {car.is_available ? "Available" : "Unavailable"}
                            </Badge>
                          </div>
                        </CardHeader>
                        <CardContent>
                          <div className="space-y-2">
                            <div className="flex justify-between text-sm">
                              <span className="text-muted-foreground">Price/day:</span>
                              <span className="font-semibold text-accent">
                                ${car.price_per_day}
                              </span>
                            </div>
                            <div className="flex justify-between text-sm">
                              <span className="text-muted-foreground">Bookings:</span>
                              <span>{car.total_bookings}</span>
                            </div>
                            <div className="flex justify-between text-sm">
                              <span className="text-muted-foreground">Rating:</span>
                              <div className="flex items-center gap-1">
                                <Star className="h-3 w-3 fill-accent text-accent" />
                                <span>{car.average_rating.toFixed(1)}</span>
                              </div>
                            </div>
                          </div>
                          <Button variant="ghost-neon" size="sm" className="w-full mt-4">
                            Manage Car
                          </Button>
                        </CardContent>
                      </Card>
                    ))}
                  </div>
                )}
              </CardContent>
            </Card>
          </TabsContent>

          <TabsContent value="renter" className="space-y-6">
            {/* Recent Bookings */}
            <Card className="glass-card">
              <CardHeader>
                <CardTitle className="flex items-center gap-2">
                  <Clock className="h-5 w-5 text-accent" />
                  Recent Bookings
                </CardTitle>
                <CardDescription>
                  Your rental history and upcoming trips
                </CardDescription>
              </CardHeader>
              <CardContent>
                {recentBookings.length === 0 ? (
                  <div className="text-center py-12">
                    <Calendar className="h-12 w-12 text-muted-foreground mx-auto mb-4" />
                    <h3 className="text-lg font-semibold mb-2">No bookings yet</h3>
                    <p className="text-muted-foreground mb-4">
                      Explore amazing cars in your area
                    </p>
                    <Button variant="hero" onClick={() => window.location.href = '/'}>
                      <MapPin className="h-4 w-4 mr-2" />
                      Browse Cars
                    </Button>
                  </div>
                ) : (
                  <div className="space-y-4">
                    {recentBookings.map((booking) => (
                      <Card key={booking.id} className="border-secondary/20">
                        <CardContent className="p-4">
                          <div className="flex items-center justify-between">
                            <div className="space-y-1">
                              <p className="font-semibold">
                                {booking.car.brand} {booking.car.model}
                              </p>
                              <p className="text-sm text-muted-foreground">
                                {new Date(booking.start_date).toLocaleDateString()} - {new Date(booking.end_date).toLocaleDateString()}
                              </p>
                            </div>
                            <div className="text-right space-y-1">
                              <Badge 
                                variant={
                                  booking.status === 'confirmed' ? 'default' :
                                  booking.status === 'pending' ? 'secondary' :
                                  booking.status === 'completed' ? 'default' : 'destructive'
                                }
                                className={
                                  booking.status === 'confirmed' ? 'bg-accent' :
                                  booking.status === 'completed' ? 'bg-success' : ''
                                }
                              >
                                {booking.status}
                              </Badge>
                              <p className="text-sm font-semibold text-accent">
                                ${booking.total_amount}
                              </p>
                            </div>
                          </div>
                        </CardContent>
                      </Card>
                    ))}
                  </div>
                )}
              </CardContent>
            </Card>
          </TabsContent>

          <TabsContent value="settings" className="space-y-6">
            <Card className="glass-card">
              <CardHeader>
                <CardTitle>Profile Settings</CardTitle>
                <CardDescription>
                  Manage your account and preferences
                </CardDescription>
              </CardHeader>
              <CardContent>
                <div className="space-y-4">
                  <Button variant="ghost-neon" className="w-full justify-start">
                    <Settings className="h-4 w-4 mr-2" />
                    Edit Profile
                  </Button>
                  <Button variant="ghost-neon" className="w-full justify-start">
                    <Award className="h-4 w-4 mr-2" />
                    View Badges
                  </Button>
                  <Button variant="outline" className="w-full justify-start">
                    Sign Out
                  </Button>
                </div>
              </CardContent>
            </Card>
          </TabsContent>
        </Tabs>
      </div>
    </div>
  );
};

export default Dashboard;