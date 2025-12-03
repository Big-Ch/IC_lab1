import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { Organization, OrganizationType, Coordinates, Address } from '../../json';
import { OrganizationService } from '../../service/organization.service';

@Component({
  selector: 'app-organization-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './organization-form.component.html',
  styleUrl: './organization-form.component.css'
})
export class OrganizationFormComponent implements OnInit {
  organization: Organization = {
    id: 0,
    name: '',
    coordinates: { id: 0, x: null, y: null },
    annualTurnover: 1,
    employeesCount: 1,
    rating: 0.1,
    type: OrganizationType.GOVERNMENT,
    officialAddress: { id: 0, street: null },
    postalAddress: { id: 0, street: null }
  };

  organizationTypes = Object.values(OrganizationType);
  isEditMode = false;
  errorMessage = '';

  constructor(
    private organizationService: OrganizationService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.isEditMode = true;
      this.loadOrganization(+id);
    }
  }

  loadOrganization(id: number): void {
    this.organizationService.getOrganization(id).subscribe({
      next: (organization) => {
        this.organization = organization;
        if (!this.organization.officialAddress) {
          this.organization.officialAddress = { id: 0, street: null };
        }
        if (!this.organization.postalAddress) {
          this.organization.postalAddress = { id: 0, street: null };
        }
      },
      error: (error) => {
        console.error('Error loading organization:', error);
        this.errorMessage = 'Error loading organization';
      }
    });
  }

  onSubmit(): void {
    this.errorMessage = '';

    // Additional validation
    if (!this.organization.name || this.organization.name.trim() === '') {
      this.errorMessage = 'Validation Error: Name is required and cannot be empty';
      return;
    }

    if (!this.organization.coordinates.x && this.organization.coordinates.x !== 0) {
      this.errorMessage = 'Validation Error: X coordinate is required';
      return;
    }

    if (!this.organization.coordinates.y && this.organization.coordinates.y !== 0) {
      this.errorMessage = 'Validation Error: Y coordinate is required';
      return;
    }

    if (this.organization.coordinates.y && this.organization.coordinates.y > 458) {
      this.errorMessage = 'Validation Error: Y coordinate must not exceed 458';
      return;
    }

    if (!this.organization.annualTurnover || this.organization.annualTurnover <= 0) {
      this.errorMessage = 'Validation Error: Annual turnover must be a positive value (greater than 0)';
      return;
    }

    if (!this.organization.employeesCount || this.organization.employeesCount <= 0) {
      this.errorMessage = 'Validation Error: Employees count must be a positive integer (greater than 0)';
      return;
    }

    if (!this.organization.rating || this.organization.rating <= 0) {
      this.errorMessage = 'Validation Error: Rating must be a positive value (greater than 0)';
      return;
    }

    if (!this.organization.type) {
      this.errorMessage = 'Validation Error: Organization type is required';
      return;
    }

    if (this.organization.officialAddress?.street && this.organization.officialAddress.street.length > 180) {
      this.errorMessage = 'Validation Error: Official address street cannot exceed 180 characters';
      return;
    }

    if (this.organization.postalAddress?.street && this.organization.postalAddress.street.length > 180) {
      this.errorMessage = 'Validation Error: Postal address street cannot exceed 180 characters';
      return;
    }

    const operation = this.isEditMode
      ? this.organizationService.updateOrganization(this.organization)
      : this.organizationService.createOrganization(this.organization);

    operation.subscribe({
      next: () => {
        this.router.navigate(['/organizations']);
      },
      error: (error) => {
        console.error('Error saving organization:', error);
        if (error.error && typeof error.error === 'string') {
          this.errorMessage = `Server Error: ${error.error}`;
        } else if (error.error?.message) {
          this.errorMessage = `Server Error: ${error.error.message}`;
        } else if (error.message) {
          this.errorMessage = `Error: ${error.message}`;
        } else {
          this.errorMessage = 'Error: Unable to save organization. Please check your input and try again.';
        }
      }
    });
  }

  cancel(): void {
    this.router.navigate(['/organizations']);
  }
}

