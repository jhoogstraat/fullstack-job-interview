import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Booking, LoyaltyScore } from './models';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly http = inject(HttpClient);

  getBookings(): Observable<Booking[]> {
    return this.http.get<Booking[]>('/api/bookings');
  }

  getLoyaltyScore(bookingCode: string): Observable<LoyaltyScore> {
    return this.http.get<LoyaltyScore>(`/api/loyalty/${bookingCode}`);
  }
}
