import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Organization, OrganizationType, Address } from '../../json';
import { OrganizationService } from '../../service/organization.service';

@Component({
  selector: 'app-organization-operations',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './organization-operations.component.html',
  styleUrl: './organization-operations.component.css'
})
export class OrganizationOperationsComponent {
  // Delete by type
  selectedType: OrganizationType = OrganizationType.GOVERNMENT;
  organizationTypes = Object.values(OrganizationType);
  
  // Sum ratings
  sumRatings: number | null = null;
  
  // Name starts with
  namePrefix = '';
  organizationsByName: Organization[] = [];
  
  // Average employees top 10
  averageEmployees: number | null = null;
  
  // Change address top 2
  newAddressStreet = '';
  updatedOrganizations: Organization[] = [];
  
  errorMessage = '';
  successMessage = '';

  constructor(private organizationService: OrganizationService) {}

  deleteByType(): void {
    this.clearMessages();
    if (!this.selectedType) {
      this.errorMessage = 'Validation Error: Please select an organization type';
      return;
    }
    this.organizationService.deleteByType(this.selectedType).subscribe({
      next: (response: any) => {
        console.log('Delete response:', response);
        // Обрабатываем JSON ответ с полем message
        if (response && response.message) {
          this.successMessage = response.message;
        } else if (typeof response === 'string') {
          this.successMessage = response;
        } else {
          this.successMessage = `Organization with type ${this.selectedType} deleted successfully`;
        }
      },
      error: (error) => {
        console.error('Delete error:', error);
        // Проверяем различные форматы ошибок
        if (error.error && error.error.message) {
          this.errorMessage = error.error.message;
        } else if (typeof error.error === 'string') {
          try {
            const parsed = JSON.parse(error.error);
            this.errorMessage = parsed.message || error.error;
          } catch {
            this.errorMessage = error.error;
          }
        } else if (error.message) {
          this.errorMessage = error.message;
        } else if (error.status === 404) {
          this.errorMessage = `No organization found with type ${this.selectedType}`;
        } else {
          this.errorMessage = `Unable to delete organization. ${error.statusText || 'Unknown error'}`;
        }
      }
    });
  }

  calculateSumRatings(): void {
    this.clearMessages();
    this.organizationService.sumRatings().subscribe({
      next: (response) => {
        this.sumRatings = response.sumRatings;
        this.successMessage = 'Sum of ratings calculated successfully';
      },
      error: (error) => {
        if (error.error && typeof error.error === 'string') {
          this.errorMessage = `Error: ${error.error}`;
        } else {
          this.errorMessage = 'Error: Unable to calculate sum of ratings. Please try again later.';
        }
      }
    });
  }

  searchByNamePrefix(): void {
    this.clearMessages();
    if (!this.namePrefix || !this.namePrefix.trim()) {
      this.errorMessage = 'Validation Error: Please enter a name prefix to search';
      return;
    }
    
    if (this.namePrefix.trim().length < 1) {
      this.errorMessage = 'Validation Error: Name prefix must be at least 1 character long';
      return;
    }
    
    this.organizationService.getByNameStartsWith(this.namePrefix.trim()).subscribe({
      next: (organizations) => {
        this.organizationsByName = organizations;
        if (organizations.length === 0) {
          this.successMessage = `No organizations found with name starting with "${this.namePrefix.trim()}"`;
        } else {
          this.successMessage = `Found ${organizations.length} organization(s) with name starting with "${this.namePrefix.trim()}"`;
        }
      },
      error: (error) => {
        if (error.error && typeof error.error === 'string') {
          this.errorMessage = `Error: ${error.error}`;
        } else {
          this.errorMessage = 'Error: Unable to search organizations. Please try again later.';
        }
      }
    });
  }

  calculateAverageEmployeesTop10(): void {
    this.clearMessages();
    this.organizationService.averageEmployeesTop10().subscribe({
      next: (response) => {
        this.averageEmployees = response.averageEmployees;
        this.successMessage = 'Average employees for top 10 organizations calculated successfully';
      },
      error: (error) => {
        if (error.error && typeof error.error === 'string') {
          this.errorMessage = `Error: ${error.error}`;
        } else {
          this.errorMessage = 'Error: Unable to calculate average employees. Please try again later.';
        }
      }
    });
  }

  changeAddressTop2(): void {
    this.clearMessages();
    if (!this.newAddressStreet || !this.newAddressStreet.trim()) {
      this.errorMessage = 'Validation Error: Please enter a new address street';
      return;
    }
    
    if (this.newAddressStreet.trim().length > 180) {
      this.errorMessage = 'Validation Error: Address street cannot exceed 180 characters';
      return;
    }
    
    const address: Address = {
      id: 0,
      street: this.newAddressStreet.trim()
    };
    
    this.organizationService.changeAddressTop2(address).subscribe({
      next: (organizations) => {
        this.updatedOrganizations = organizations;
        if (organizations.length === 0) {
          this.successMessage = 'No organizations found to update';
        } else {
          this.successMessage = `Address successfully updated for ${organizations.length} organization(s)`;
        }
      },
      error: (error) => {
        if (error.error && typeof error.error === 'string') {
          this.errorMessage = `Error: ${error.error}`;
        } else {
          this.errorMessage = 'Error: Unable to change address. Please check your input and try again.';
        }
      }
    });
  }

  private clearMessages(): void {
    this.errorMessage = '';
    this.successMessage = '';
  }
}

