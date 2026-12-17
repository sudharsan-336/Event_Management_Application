import { request, json } from './api';
import type { VenueItem, VenueRequest } from '../types';
export const venueService = {
  all: () => request<VenueItem[]>('/venues'),
  create: (data: VenueRequest) => request<VenueItem>('/venues', json('POST', data)),
  update: (id: number, data: VenueRequest) => request<VenueItem>(`/venues/${id}`, json('PUT', data)),
  remove: (id: number) => request<void>(`/venues/${id}`, json('DELETE'))
};
