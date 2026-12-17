import { request, json } from './api';
import type { EventItem, EventRequest, AttendeeItem } from '../types';
export const eventService = {
  all: () => request<EventItem[]>('/events'),
  create: (data: EventRequest) => request<EventItem>('/events', json('POST', data)),
  update: (id: number, data: EventRequest) => request<EventItem>(`/events/${id}`, json('PUT', data)),
  remove: (id: number) => request<void>(`/events/${id}`, json('DELETE')),
  attendees: (id: number) => request<AttendeeItem[]>(`/events/${id}/attendees`)
};
