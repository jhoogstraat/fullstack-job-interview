export interface Booking {
  id: number;
  bookingCode: string;
  passengerName: string;
  origin: string;
  destination: string;
  status: string;
  createdAt: string;
}

export interface LoyaltyScore {
  bookingCode: string;
  priority: 'LOW' | 'MEDIUM' | 'HIGH';
  reason: string;
  bonusMiles: number;
  routeSegment: string;
}
