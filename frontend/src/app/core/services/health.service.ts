import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ApiService } from './api.service';

/**
 * Service for health check operations
 */
@Injectable({
  providedIn: 'root'
})
export class HealthService {
  constructor(private apiService: ApiService) {}

  /**
   * Check backend health status
   */
  checkHealth(): Observable<{ status: string }> {
    return this.apiService.get<{ status: string }>('/health');
  }
}
