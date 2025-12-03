import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { Organization } from '../../json';
import { OrganizationService } from '../../service/organization.service';

@Component({
  selector: 'app-organization-view',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './organization-view.component.html',
  styleUrl: './organization-view.component.css'
})
export class OrganizationViewComponent implements OnInit {
  organization: Organization | null = null;
  errorMessage = '';

  constructor(
    private organizationService: OrganizationService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.loadOrganization(+id);
    }
  }

  loadOrganization(id: number): void {
    this.organizationService.getOrganization(id).subscribe({
      next: (organization) => {
        this.organization = organization;
      },
      error: (error) => {
        console.error('Error loading organization:', error);
        this.errorMessage = 'Organization not found';
      }
    });
  }

  editOrganization(): void {
    if (this.organization) {
      this.router.navigate(['/organization/edit', this.organization.id]);
    }
  }

  deleteOrganization(): void {
    if (this.organization && confirm('Are you sure you want to delete this organization?')) {
      this.organizationService.deleteOrganization(this.organization.id).subscribe({
        next: () => {
          this.router.navigate(['/organizations']);
        },
        error: (error) => {
          console.error('Error deleting organization:', error);
          alert('Error deleting organization');
        }
      });
    }
  }

  back(): void {
    this.router.navigate(['/organizations']);
  }
}

