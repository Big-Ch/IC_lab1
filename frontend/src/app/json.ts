export interface Coordinates {
  id: number;
  x: number | null;
  y: number | null;
}

export interface Address {
  id: number;
  street: string | null;
}

export interface Location {
  id: number;
  x: number;
  y: number;
  name: string | null;
}

export interface Organization {
  id: number;
  name: string;
  coordinates: Coordinates;
  creationDate?: string;
  officialAddress?: Address | null;
  annualTurnover: number;
  employeesCount: number;
  rating: number;
  type: OrganizationType;
  postalAddress?: Address | null;
}

export interface Movie {
  id: number;
  name: string;
  coordinates: Coordinates;
  creationDate?: string;
  oscarsCount?: number;
  budget: number;
  totalBoxOffice: number;
  mpaaRating: MpaaRating;
  director: Person;
  screenwriter?: Person;
  operator: Person;
  length?: number;
  goldenPalmCount: number;
  genre?: MovieGenre;
}

export interface PaginatedResponse<T> {
  data: T[];
  currentPage: number;
  pageSize: number;
  totalItems: number;
  totalPages: number;
}

export interface Person {
  id: number;
  name: string;
  eyeColor?: Color;
  hairColor: Color;
  location?: Location;
  weight?: number;
}

export enum Color {
  GREEN = 'GREEN',
  BLUE = 'BLUE',
  YELLOW = 'YELLOW',
  ORANGE = 'ORANGE'
}

export enum Country {
  RUSSIA = 'RUSSIA',
  INDIA = 'INDIA',
  JAPAN = 'JAPAN'
}

export enum MovieGenre {
  MUSICAL = 'MUSICAL',
  TRAGEDY = 'TRAGEDY',
  THRILLER = 'THRILLER',
  HORROR = 'HORROR',
  SCIENCE_FICTION = 'SCIENCE_FICTION'
}

export enum MpaaRating {
  G = 'G',
  PG = 'PG',
  PG_13 = 'PG_13',
  R = 'R'
}

export enum OrganizationType {
  GOVERNMENT = 'GOVERNMENT',
  PRIVATE_LIMITED_COMPANY = 'PRIVATE_LIMITED_COMPANY',
  OPEN_JOINT_STOCK_COMPANY = 'OPEN_JOINT_STOCK_COMPANY'
}
