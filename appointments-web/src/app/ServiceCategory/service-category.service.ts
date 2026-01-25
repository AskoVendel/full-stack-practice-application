import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ServiceCategory} from './service-category'

@Injectable({ providedIn: 'root' })
export class ServiceCategoryService {
  constructor(private http: HttpClient) {}

  getServices(): Observable<ServiceCategory[]> {
    return this.http.get<ServiceCategory[]>('/api/services');
  }
}