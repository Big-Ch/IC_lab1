import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Coordinates } from '../json';

@Injectable({
  providedIn: 'root'
})
export class CoordinatesService {
  private apiUrl = environment.apiUrl + '/coordinates';

  constructor(private http: HttpClient) {}

  getCoordinates(id: number): Observable<Coordinates> {
    return this.http.get<Coordinates>(`${this.apiUrl}/${id}`);
  }

  getAllCoordinates(): Observable<Coordinates[]> {
    return this.http.get<Coordinates[]>(this.apiUrl);
  }

  createCoordinates(coordinates: Coordinates): Observable<Coordinates> {
    return this.http.post<Coordinates>(this.apiUrl, coordinates);
  }

  deleteCoordinates(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  updateCoordinates(coordinates: Coordinates): Observable<Coordinates> {
    return this.http.patch<Coordinates>(this.apiUrl, coordinates);
  }
}
