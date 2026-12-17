import { request, json } from './api';
import type { AttendeeItem, AttendeeRequest } from '../types';
export const attendeeService = {
  all: () => request<AttendeeItem[]>('/attendees'),
  create: (data: AttendeeRequest) => request<AttendeeItem>('/attendees', json('POST', data)),
  update: (id: number, data: AttendeeRequest) => request<AttendeeItem>(`/attendees/${id}`, json('PUT', data)),
  remove: (id: number) => request<void>(`/attendees/${id}`, json('DELETE')),
  byContact: (contact: string) => request<AttendeeItem>(`/attendees/contact/${encodeURIComponent(contact)}`),
  addToVenue: (attendeeId: number, venueId: number) => request<void>(`/attendees/${attendeeId}/venues/${venueId}`, json('POST'))
};
