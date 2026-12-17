import { useEffect, useMemo, useState } from 'react';
import type { FormEvent } from 'react';
import type { PageName, EventItem, VenueItem, OrganizerItem, AttendeeItem } from './types';
import { eventService } from './services/eventService';
import { venueService } from './services/venueService';
import { organizerService } from './services/organizerService';
import { attendeeService } from './services/attendeeService';

type AnyItem = EventItem | VenueItem | OrganizerItem | AttendeeItem;
const pages: PageName[] = ['Dashboard', 'Events', 'Venues', 'Organizers', 'Attendees'];

export default function App() {
  const [page, setPage] = useState<PageName>('Dashboard');
  const [events, setEvents] = useState<EventItem[]>([]);
  const [venues, setVenues] = useState<VenueItem[]>([]);
  const [organizers, setOrganizers] = useState<OrganizerItem[]>([]);
  const [attendees, setAttendees] = useState<AttendeeItem[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [notice, setNotice] = useState('');
  const [search, setSearch] = useState('');
  const [showForm, setShowForm] = useState(false);

  async function loadAll() {
    setLoading(true); setError('');
    try {
      const [e, v, o, a] = await Promise.all([
        eventService.all(), venueService.all(), organizerService.all(), attendeeService.all()
      ]);
      setEvents(e); setVenues(v); setOrganizers(o); setAttendees(a);
    } catch (err) { setError(err instanceof Error ? err.message : 'Unable to load data.'); }
    finally { setLoading(false); }
  }
  useEffect(() => { void loadAll(); }, []);

  const title = page === 'Dashboard' ? 'Overview' : page;
  const currentItems: AnyItem[] = page === 'Events' ? events : page === 'Venues' ? venues :
    page === 'Organizers' ? organizers : attendees;
  const filtered = useMemo(() => currentItems.filter((item) =>
    JSON.stringify(item).toLowerCase().includes(search.toLowerCase())), [currentItems, search]);

  async function deleteItem(item: AnyItem) {
    if (!('id' in item) || !window.confirm(`Delete this ${page.slice(0, -1).toLowerCase()}?`)) return;
    try {
      if (page === 'Events') await eventService.remove(item.id);
      if (page === 'Venues') await venueService.remove(item.id);
      if (page === 'Organizers') await organizerService.remove(item.id);
      if (page === 'Attendees') await attendeeService.remove(item.id);
      setNotice('Record deleted successfully.'); await loadAll();
    } catch (err) { setError(err instanceof Error ? err.message : 'Delete failed.'); }
  }

  async function createRecord(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    const form = new FormData(event.currentTarget);
    try {
      if (page === 'Events') {
        await eventService.create({
          title: String(form.get('title')), eventDate: String(form.get('eventDate')),
          description: String(form.get('description')),
          venueId: form.get('venueId') ? Number(form.get('venueId')) : null
        });
      } else if (page === 'Venues') {
        await venueService.create({ name: String(form.get('name')), location: String(form.get('location')), capacity: Number(form.get('capacity')) });
      } else if (page === 'Organizers') {
        await organizerService.create({
          name: String(form.get('name')), email: String(form.get('email')),
          organization: String(form.get('organization')), eventId: Number(form.get('eventId'))
        });
      } else if (page === 'Attendees') {
        await attendeeService.create({ name: String(form.get('name')), email: String(form.get('email')), contact: String(form.get('contact')) });
      }
      setShowForm(false); setNotice(`${page.slice(0, -1)} created successfully.`); await loadAll();
    } catch (err) { setError(err instanceof Error ? err.message : 'Unable to save record.'); }
  }

  function renderForm() {
    if (page === 'Events') return <>
      <label>Title<input name="title" required /></label>
      <label>Event date<input name="eventDate" type="date" required /></label>
      <label>Description<textarea name="description" required /></label>
      <label>Venue<select name="venueId" defaultValue=""><option value="">No venue selected</option>{venues.map(v => <option key={v.id} value={v.id}>{v.name}</option>)}</select></label>
    </>;
    if (page === 'Venues') return <>
      <label>Name<input name="name" required /></label><label>Location<input name="location" required /></label>
      <label>Capacity<input name="capacity" type="number" min="1" required /></label>
    </>;
    if (page === 'Organizers') return <>
      <label>Name<input name="name" required /></label><label>Email<input name="email" type="email" required /></label>
      <label>Organization<input name="organization" required /></label>
      <label>Event<select name="eventId" required defaultValue=""><option value="">Select event</option>{events.map(e => <option key={e.id} value={e.id}>{e.title}</option>)}</select></label>
    </>;
    return <>
      <label>Name<input name="name" required /></label><label>Email<input name="email" type="email" required /></label>
      <label>Contact<input name="contact" required /></label>
    </>;
  }

  function renderTable() {
    if (!filtered.length) return <div className="empty">No {page.toLowerCase()} found.</div>;
    const columns = page === 'Events' ? ['id', 'title', 'eventDate', 'venueName'] :
      page === 'Venues' ? ['id', 'name', 'location', 'capacity'] :
        page === 'Organizers' ? ['id', 'name', 'email', 'organization', 'eventTitle'] : ['id', 'name', 'email', 'contact'];
    return <div className="table-wrap"><table><thead><tr>{columns.map(c => <th key={c}>{c}</th>)}<th>Actions</th></tr></thead>
      <tbody>{filtered.map((raw) => {
        const item = raw as unknown as Record<string, unknown>;
        return <tr key={String(item.id)}>{columns.map(c => <td key={c}>{String(item[c] ?? '—')}</td>)}
          <td><button className="btn danger small" onClick={() => void deleteItem(raw)}>Delete</button></td></tr>;
      })}</tbody></table></div>;
  }

  return <div className="app-shell">
    <aside className="sidebar">
      <div className="brand"><span className="brand-mark">E</span><div><strong>EventFlow</strong><small>Management portal</small></div></div>
      <div className="nav-label">WORKSPACE</div>
      {pages.map(p => <button key={p} className={`nav-item ${page === p ? 'active' : ''}`} onClick={() => { setPage(p); setSearch(''); setError(''); setNotice(''); }}>
        <span className="nav-icon">{({ Dashboard: '◫', Events: '▦', Venues: '⌂', Organizers: '♙', Attendees: '♧' } as Record<string, string>)[p]}</span>{p}
      </button>)}
      <div className="sidebar-bottom"><span className="status-dot"></span> API workspace</div>
    </aside>
    <main className="main-area">
      <header className="topbar"><div><span className="eyebrow">EVENT MANAGEMENT</span><h1>{title}</h1></div><div className="profile"><span className="avatar">A</span><div><strong>Administrator</strong><small>Workspace</small></div></div></header>
      <section className="content">
        {error && <div className="alert error">{error}<button onClick={() => setError('')}>×</button></div>}
        {notice && <div className="alert success">{notice}<button onClick={() => setNotice('')}>×</button></div>}
        {page === 'Dashboard' ? <>
          <div className="welcome"><div><span className="eyebrow light">YOUR WORKSPACE</span><h2>Manage every event in one place.</h2><p>Keep venues, organizers, and attendees organized.</p></div><div className="welcome-symbol">✦</div></div>
          <div className="stats-grid">
            {[['Total events', events.length, '▦'], ['Total venues', venues.length, '⌂'], ['Organizers', organizers.length, '♙'], ['Attendees', attendees.length, '♧']].map(([label, value, icon]) =>
              <div className="stat-card" key={String(label)}><div className="stat-icon">{icon}</div><span>{label}</span><strong>{value}</strong><small>Current records</small></div>)}
          </div>
          <div className="panel"><div className="panel-heading"><div><h3>Recent events</h3><p>Latest events in your workspace</p></div><button className="btn secondary" onClick={() => setPage('Events')}>View all</button></div>
            {events.slice(0, 5).length ? <div className="table-wrap"><table><thead><tr><th>Event</th><th>Date</th><th>Venue</th></tr></thead><tbody>{events.slice(0, 5).map(e => <tr key={e.id}><td>{e.title}</td><td>{e.eventDate}</td><td>{e.venueName || '—'}</td></tr>)}</tbody></table></div> : <div className="empty">Your events will appear here.</div>}
          </div>
        </> : <div className="panel">
          <div className="panel-heading"><div><h3>All {page}</h3><p>Manage your {page.toLowerCase()} records.</p></div>
            <button className="btn primary" onClick={() => setShowForm(true)}>＋ Add {page.slice(0, -1)}</button></div>
          <div className="toolbar"><input className="search" placeholder={`Search ${page.toLowerCase()}...`} value={search} onChange={e => setSearch(e.target.value)} /><span>{filtered.length} records</span></div>
          {loading ? <div className="empty">Loading records...</div> : renderTable()}
        </div>}
      </section>
    </main>
    {showForm && <div className="modal-backdrop" onMouseDown={e => { if (e.target === e.currentTarget) setShowForm(false); }}>
      <form className="modal" onSubmit={createRecord}><div className="modal-head"><div><span className="eyebrow">NEW RECORD</span><h2>Add {page.slice(0, -1)}</h2></div><button type="button" className="close" onClick={() => setShowForm(false)}>×</button></div>
        {renderForm()}<div className="modal-actions"><button type="button" className="btn secondary" onClick={() => setShowForm(false)}>Cancel</button><button className="btn primary" type="submit">Save record</button></div>
      </form>
    </div>}
  </div>;
}
