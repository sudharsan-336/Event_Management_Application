export type PageName = 'Dashboard' | 'Events' | 'Venues' | 'Organizers' | 'Attendees';

export interface EventItem {
  id: number; title: string; eventDate: string; description: string;
  venueId: number | null; venueName: string | null;
}
export interface VenueItem {
  id: number; name: string; location: string; capacity: number;
  eventIds: number[]; attendeeIds: number[];
}
export interface OrganizerItem {
  id: number; name: string; email: string; organization: string;
  eventId: number | null; eventTitle: string | null;
}
export interface AttendeeItem {
  id: number; name: string; email: string; contact: string; venueIds: number[];
}
export interface EventRequest { title: string; eventDate: string; description: string; venueId: number | null; }
export interface VenueRequest { name: string; location: string; capacity: number; }
export interface OrganizerRequest { name: string; email: string; organization: string; eventId: number; }
export interface AttendeeRequest { name: string; email: string; contact: string; }
