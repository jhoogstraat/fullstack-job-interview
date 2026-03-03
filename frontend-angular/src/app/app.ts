import { CommonModule } from '@angular/common';
import { Component, OnInit, inject, signal } from '@angular/core';
import { catchError, forkJoin, of } from 'rxjs';
import { ApiService } from './api.service';
import { Booking, LoyaltyScore } from './models';

@Component({
  selector: 'app-root',
  imports: [CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {
  private readonly apiService = inject(ApiService);

  readonly title = 'JVTS Interview Dashboard';
  readonly loading = signal(true);
  readonly error = signal<string | null>(null);
  readonly bookings = signal<Booking[]>([]);
  readonly loyaltyScore = signal<LoyaltyScore | null>(null);

  ngOnInit(): void {
    forkJoin({
      bookings: this.apiService.getBookings(),
      loyalty: this.apiService.getLoyaltyScore('LH1234')
    })
      .pipe(
        catchError(() => {
          this.error.set('Backend not reachable. Start Docker compose first.');
          return of({ bookings: [], loyalty: null });
        })
      )
      .subscribe(({ bookings, loyalty }) => {
        this.bookings.set(bookings);
        this.loyaltyScore.set(loyalty);
        this.loading.set(false);
      });
  }
}
