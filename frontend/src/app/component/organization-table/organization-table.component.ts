import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { Organization, PaginatedResponse } from '../../json';
import { OrganizationService } from '../../service/organization.service';

@Component({
  selector: 'app-organization-table',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './organization-table.component.html',
  styleUrl: './organization-table.component.css'
})
export class OrganizationTableComponent implements OnInit, OnDestroy {
  organizations: Organization[] = [];
  currentPage: number = 1;
  pageSize: number = 10;
  totalPages: number = 0;
  totalItems: number = 0;
  
  sortBy: string = 'id';
  sortOrder: string = 'ASC';
  filterField: string = '';
  filterValue: string = '';
  filterOperation: string = 'CONTAINS';

  private ws: WebSocket | null = null;

  constructor(
    private organizationService: OrganizationService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadOrganizations();
    this.connectWebSocket();
  }

  ngOnDestroy(): void {
    if (this.ws) {
      this.ws.close();
    }
  }

  connectWebSocket(): void {
    // Используем тот же хост что и приложение
    const protocol = window.location.protocol === 'https:' ? 'wss:' : 'ws:';
    const host = window.location.hostname;
    const port = window.location.port || '8080';
    const wsUrl = `${protocol}//${host}:${port}/lab1/ws/organizations`;
    
    console.log('Connecting to WebSocket:', wsUrl);
    this.ws = new WebSocket(wsUrl);

    this.ws.onmessage = (event) => {
      console.log('WebSocket message:', event.data);
      // Reload organizations when changes occur
      this.loadOrganizations();
    };

    this.ws.onerror = (error) => {
      console.error('WebSocket error:', error);
    };

    this.ws.onclose = () => {
      console.log('WebSocket closed, reconnecting...');
      setTimeout(() => this.connectWebSocket(), 3000);
    };
  }

  loadOrganizations(): void {
    this.organizationService.getAllOrganizations(
      this.currentPage,
      this.pageSize,
      this.sortBy,
      this.sortOrder,
      this.filterField || undefined,
      this.filterOperation,
      this.filterValue || undefined
    ).subscribe({
      next: (response: PaginatedResponse<Organization>) => {
        this.organizations = response.data;
        this.currentPage = response.currentPage;
        this.totalPages = response.totalPages;
        this.totalItems = response.totalItems;
      },
      error: (error) => {
        console.error('Error loading organizations:', error);
      }
    });
  }

  onSort(field: string): void {
    if (this.sortBy === field) {
      this.sortOrder = this.sortOrder === 'ASC' ? 'DESC' : 'ASC';
    } else {
      this.sortBy = field;
      this.sortOrder = 'ASC';
    }
    this.loadOrganizations();
  }

  onFilter(): void {
    this.currentPage = 1;
    this.loadOrganizations();
  }

  clearFilter(): void {
    this.filterField = '';
    this.filterValue = '';
    this.currentPage = 1;
    this.loadOrganizations();
  }

  onPageChange(page: number): void {
    if (page >= 1 && page <= this.totalPages) {
      this.currentPage = page;
      this.loadOrganizations();
    }
  }

  viewOrganization(id: number): void {
    this.router.navigate(['/organization', id]);
  }

  editOrganization(id: number): void {
    this.router.navigate(['/organization/edit', id]);
  }

  deleteOrganization(id: number): void {
    if (confirm('Are you sure you want to delete this organization?')) {
      this.organizationService.deleteOrganization(id).subscribe({
        next: () => {
          this.loadOrganizations();
        },
        error: (error) => {
          console.error('Error deleting organization:', error);
          alert('Error deleting organization');
        }
      });
    }
  }

  createOrganization(): void {
    this.router.navigate(['/organization/create']);
  }

  get pages(): number[] {
    return Array.from({ length: this.totalPages }, (_, i) => i + 1);
  }
}

