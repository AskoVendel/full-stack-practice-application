import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Practitioner } from './practitioner'

@Injectable({ providedIn: 'root' })
export class PractitionerService {
  constructor(private http: HttpClient) {}

  getPractitioners(): Observable<Practitioner[]> {
    return this.http.get<Practitioner[]>('/api/practitioners');
  }
}