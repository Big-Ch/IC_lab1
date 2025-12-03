import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Organization, PaginatedResponse, OrganizationType, Address } from '../json';

@Injectable({
  providedIn: 'root'
})
export class OrganizationService {
  private apiUrl = environment.apiUrl + '/organizations';
  private opsApiUrl = environment.apiUrl + '/organizations/operations';

  constructor(private http: HttpClient) {}

  getOrganization(id: number): Observable<Organization> {
    return this.http.get<Organization>(`${this.apiUrl}/${id}`);
  }

  getAllOrganizations(
    page: number = 1,
    size: number = 10,
    sortBy: string = 'id',
    sortOrder: string = 'ASC',
    filterField?: string,
    filterOperation?: string,
    filterValue?: string
  ): Observable<PaginatedResponse<Organization>> {
    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString())
      .set('sortBy', sortBy)
      .set('sortOrder', sortOrder);

    if (filterField && filterValue) {
      params = params
        .set('filterField', filterField)
        .set('filterValue', filterValue);
      
      if (filterOperation) {
        params = params.set('filterOperation', filterOperation);
      }
    }

    return this.http.get<PaginatedResponse<Organization>>(this.apiUrl, { params });
  }

  createOrganization(organization: Organization): Observable<Organization> {
    return this.http.post<Organization>(this.apiUrl, organization);
  }

  deleteOrganization(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  updateOrganization(organization: Organization): Observable<Organization> {
    return this.http.patch<Organization>(this.apiUrl, organization);
  }

  getOrganizationTypes(): Observable<OrganizationType[]> {
    return this.http.get<OrganizationType[]>(`${this.apiUrl}/types`);
  }

  // Special operations
  deleteByType(type: string): Observable<any> {
    return this.http.delete<any>(`${this.opsApiUrl}/delete-by-type/${type}`);
  }

  sumRatings(): Observable<{ sumRatings: number }> {
    return this.http.get<{ sumRatings: number }>(`${this.opsApiUrl}/sum-ratings`);
  }

  getByNameStartsWith(prefix: string): Observable<Organization[]> {
    return this.http.get<Organization[]>(`${this.opsApiUrl}/name-starts-with/${prefix}`);
  }

  averageEmployeesTop10(): Observable<{ averageEmployees: number }> {
    return this.http.get<{ averageEmployees: number }>(`${this.opsApiUrl}/average-employees-top10`);
  }

  changeAddressTop2(address: Address): Observable<Organization[]> {
    return this.http.patch<Organization[]>(`${this.opsApiUrl}/change-address-top2`, address);
  }
}

