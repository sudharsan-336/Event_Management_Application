import { request, json } from './api';
import type { OrganizerItem, OrganizerRequest } from '../types';
export const organizerService = {
  all: () => request<OrganizerItem[]>('/organizers'),
  create: (data: OrganizerRequest) => request<OrganizerItem>('/organizers', json('POST', data)),
  remove: (id: number) => request<void>(`/organizers/${id}`, json('DELETE'))
};
