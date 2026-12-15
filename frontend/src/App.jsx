import { useMemo, useState } from 'react'
import {
  Bell,
  CalendarDays,
  ChevronLeft,
  ChevronRight,
  CircleDot,
  ClipboardList,
  Headphones,
  Image,
  LayoutGrid,
  Megaphone,
  Menu,
  MessageSquare,
  MoreHorizontal,
  Package,
  Paperclip,
  Phone,
  Plus,
  Search,
  Send,
  Settings,
  Smile,
  Sparkles,
  Store,
  Users,
  Video,
  X,
} from 'lucide-react'
import './App.css'

const navItems = [
  { label: 'Tin nhắn', icon: MessageSquare, active: true },
  { label: 'Cửa hàng', icon: Store },
  { label: 'Nhân viên', icon: Users },
  { label: 'Lịch', icon: CalendarDays },
  { label: 'Nhiệm vụ', icon: ClipboardList },
]

const conversations = [
  {
    id: 'ops',
    name: 'Đội vận hành',
    initials: 'VH',
    preview: 'Đã cập nhật kế hoạch giao hàng',
    time: '12:42',
    unread: 3,
    online: true,
  },
  {
    id: 'store',
    name: 'Cửa hàng Q1',
    initials: 'Q1',
    preview: 'Hàng mới đã được nhận',
    time: '11:18',
    unread: 1,
    online: true,
  },
  {
    id: 'inventory',
    name: 'Kho trung tâm',
    initials: 'KT',
    preview: 'Kiểm kê hôm nay đã hoàn tất',
    time: '09:35',
    unread: 0,
    online: false,
  },
  {
    id: 'support',
    name: 'Hỗ trợ cửa hàng',
    initials: 'HT',
    preview: 'Cảm ơn bạn, mình đã xử lý',
    time: 'Hôm qua',
    unread: 0,
    online: true,
  },
]

const initialMessages = {
  ops: [
    { id: 1, sender: 'Lan', initials: 'LN', text: 'Chào cả nhóm! Kế hoạch giao hàng hôm nay đã cập nhật.', time: '10:20', mine: false },
    { id: 2, sender: 'Bạn', initials: 'YOU', text: 'Mình đã xem. Cửa hàng Q1 cần giao trước 14 giờ phải không?', time: '10:24', mine: true },
    { id: 3, sender: 'Lan', initials: 'LN', text: 'Đúng rồi. Mình vừa xác nhận với đội giao hàng.', time: '10:26', mine: false },
    { id: 4, sender: 'Lan', initials: 'LN', text: 'Các bạn nhớ cập nhật trạng thái trong hệ thống nhé.', time: '10:28', mine: false },
  ],
  store: [
    { id: 1, sender: 'Minh', initials: 'MH', text: 'Hàng mới đã được nhận tại cửa hàng Q1.', time: '11:18', mine: false },
  ],
  inventory: [
    { id: 1, sender: 'Kho', initials: 'KT', text: 'Kiểm kê hôm nay đã hoàn tất. Không có sai lệch.', time: '09:35', mine: false },
  ],
  support: [
    { id: 1, sender: 'Hỗ trợ', initials: 'HT', text: 'Cảm ơn bạn, mình đã xử lý yêu cầu.', time: 'Hôm qua', mine: false },
  ],
}

function Avatar({ initials, online = false, small = false }) {
  return (
    <div className={`avatar ${small ? 'avatar-small' : ''}`}>
      <span>{initials}</span>
      {online && <i aria-label="Đang trực tuyến" />}
    </div>
  )
}

function App() {
  const [activeId, setActiveId] = useState('ops')
  const [query, setQuery] = useState('')
  const [draft, setDraft] = useState('')
  const [messages, setMessages] = useState(initialMessages)
  const [mobileOpen, setMobileOpen] = useState(false)

  const filteredConversations = useMemo(
    () => conversations.filter((conversation) =>
      conversation.name.toLowerCase().includes(query.toLowerCase()),
    ),
    [query],
  )

  const activeConversation = conversations.find((item) => item.id === activeId)

  const selectConversation = (id) => {
    setActiveId(id)
    setMobileOpen(false)
  }

  const sendMessage = () => {
    const text = draft.trim()
    if (!text) return

    setMessages((current) => ({
      ...current,
      [activeId]: [
        ...(current[activeId] || []),
        {
          id: Date.now(),
          sender: 'Bạn',
          initials: 'YOU',
          text,
          time: 'Vừa xong',
          mine: true,
        },
      ],
    }))
    setDraft('')
  }

  return (
    <div className="app-shell">
      <aside className="icon-rail" aria-label="Điều hướng chính">
        <button className="brand-mark" aria-label="Circle K">
          <span>K</span>
        </button>
        <nav>
          {navItems.map(({ label, icon: Icon, active }) => (
            <button key={label} className={active ? 'rail-item active' : 'rail-item'} aria-label={label}>
              <Icon size={21} />
              <span>{label}</span>
            </button>
          ))}
        </nav>
        <button className="rail-item rail-bottom" aria-label="Cài đặt">
          <Settings size={21} />
          <span>Cài đặt</span>
        </button>
      </aside>

      <aside className={`conversation-panel ${mobileOpen ? 'mobile-open' : ''}`}>
        <div className="panel-heading">
          <div>
            <span className="eyebrow">Circle K Việt Nam</span>
            <h1>Circle K Chat</h1>
          </div>
          <button className="icon-button mobile-close" onClick={() => setMobileOpen(false)} aria-label="Đóng danh sách">
            <X size={20} />
          </button>
          <button className="icon-button desktop-only" aria-label="Tin nhắn mới">
            <Plus size={20} />
          </button>
        </div>

        <label className="search-box">
          <Search size={17} />
          <input
            value={query}
            onChange={(event) => setQuery(event.target.value)}
            placeholder="Tìm cuộc trò chuyện"
          />
          <kbd>⌘ K</kbd>
        </label>

        <div className="quick-links">
          <button><Sparkles size={17} /> Nổi bật</button>
          <button><Bell size={17} /> Chưa đọc</button>
          <button><CircleDot size={17} /> Trực tuyến</button>
        </div>

        <div className="section-title">
          <span>Cửa hàng & đội nhóm</span>
          <button aria-label="Thêm nhóm"><Plus size={18} /></button>
        </div>

        <div className="conversation-list">
          {filteredConversations.map((conversation) => (
            <button
              key={conversation.id}
              className={`conversation-item ${activeId === conversation.id ? 'selected' : ''}`}
              onClick={() => selectConversation(conversation.id)}
            >
              <Avatar initials={conversation.initials} online={conversation.online} />
              <span className="conversation-copy">
                <span className="conversation-name">
                  <strong>{conversation.name}</strong>
                  <time>{conversation.time}</time>
                </span>
                <span className="conversation-preview">{conversation.preview}</span>
              </span>
              {conversation.unread > 0 && <b className="unread">{conversation.unread}</b>}
            </button>
          ))}
        </div>

        <div className="panel-footer">
          <Avatar initials="YOU" online />
          <span>
            <strong>Nguyễn Văn An</strong>
            <small>Quản lý cửa hàng</small>
          </span>
          <button aria-label="Tùy chọn tài khoản"><MoreHorizontal size={19} /></button>
        </div>
      </aside>

      <main className="chat-area">
        <header className="chat-header">
          <button className="icon-button mobile-menu" onClick={() => setMobileOpen(true)} aria-label="Mở danh sách">
            <Menu size={21} />
          </button>
          <div className="chat-person">
            <Avatar initials={activeConversation.initials} online={activeConversation.online} small />
            <div>
              <h2>{activeConversation.name}</h2>
              <p>{activeConversation.online ? 'Đang hoạt động' : 'Không trực tuyến'}</p>
            </div>
          </div>
          <div className="header-actions">
            <button className="icon-button" aria-label="Cuộc gọi video"><Video size={20} /></button>
            <button className="icon-button" aria-label="Cuộc gọi thoại"><Phone size={20} /></button>
            <button className="icon-button" aria-label="Tìm kiếm"><Search size={20} /></button>
            <button className="icon-button" aria-label="Thêm tùy chọn"><MoreHorizontal size={20} /></button>
          </div>
        </header>

        <section className="chat-content">
          <div className="day-divider"><span>Hôm nay</span></div>
          {(messages[activeId] || []).map((message) => (
            <article key={message.id} className={`message-row ${message.mine ? 'mine' : ''}`}>
              {!message.mine && <Avatar initials={message.initials} small />}
              <div className="message-stack">
                <div className="message-meta">
                  <strong>{message.sender}</strong>
                  <time>{message.time}</time>
                </div>
                <div className="bubble">{message.text}</div>
              </div>
            </article>
          ))}
        </section>

        <footer className="composer">
          <button className="icon-button" aria-label="Đính kèm"><Paperclip size={20} /></button>
          <button className="icon-button" aria-label="Gửi hình ảnh"><Image size={20} /></button>
          <div className="composer-input">
            <input
              value={draft}
              onChange={(event) => setDraft(event.target.value)}
              onKeyDown={(event) => {
                if (event.key === 'Enter') sendMessage()
              }}
              placeholder="Nhập tin nhắn..."
              aria-label="Nội dung tin nhắn"
            />
            <button aria-label="Chọn biểu tượng cảm xúc"><Smile size={20} /></button>
          </div>
          <button className="send-button" onClick={sendMessage} aria-label="Gửi tin nhắn">
            <Send size={20} />
          </button>
        </footer>
      </main>

      <aside className="context-panel" aria-label="Thông tin cuộc trò chuyện">
        <div className="context-top">
          <button className="icon-button" aria-label="Thu gọn"><ChevronRight size={20} /></button>
          <button className="icon-button" aria-label="Đóng"><X size={20} /></button>
        </div>
        <div className="context-profile">
          <Avatar initials={activeConversation.initials} online={activeConversation.online} />
          <h3>{activeConversation.name}</h3>
          <p>Nhóm vận hành cửa hàng</p>
        </div>
        <div className="context-actions">
          <button><Bell size={19} /><span>Thông báo</span></button>
          <button><LayoutGrid size={19} /><span>Tệp</span></button>
          <button><Users size={19} /><span>Thành viên</span></button>
        </div>
        <div className="context-card">
          <div className="context-card-title">
            <span><Megaphone size={18} /> Thông báo mới</span>
            <ChevronLeft size={18} />
          </div>
          <p>Kiểm tra tồn kho trước 17:00 hôm nay.</p>
        </div>
        <div className="context-card">
          <div className="context-card-title">
            <span><Package size={18} /> Hàng hóa</span>
            <ChevronRight size={18} />
          </div>
          <p>12 sản phẩm cần bổ sung tại cửa hàng.</p>
        </div>
        <div className="context-help">
          <Headphones size={20} />
          <span>
            <strong>Cần hỗ trợ?</strong>
            <small>Liên hệ đội CSKH</small>
          </span>
        </div>
      </aside>
    </div>
  )
}

export default App
