import { useMemo, useState } from 'react';

const products = [
  { id: 1, name: 'Studio Headphones', category: 'Tech', price: 2499, oldPrice: 3299, rating: '4.8', tag: 'BESTSELLER', color: 'lavender', icon: '🎧' },
  { id: 2, name: 'Everyday Backpack', category: 'Lifestyle', price: 1899, oldPrice: 2399, rating: '4.7', tag: 'POPULAR', color: 'sand', icon: '🎒' },
  { id: 3, name: 'Smart Watch Active', category: 'Tech', price: 3499, oldPrice: 4299, rating: '4.9', tag: 'NEW', color: 'mint', icon: '⌚' },
  { id: 4, name: 'Ceramic Coffee Set', category: 'Home', price: 999, oldPrice: 1299, rating: '4.6', tag: 'SALE', color: 'peach', icon: '☕' },
  { id: 5, name: 'Minimal Desk Lamp', category: 'Home', price: 1599, oldPrice: 1999, rating: '4.8', tag: 'TOP RATED', color: 'blue', icon: '💡' },
  { id: 6, name: 'Travel Bottle', category: 'Lifestyle', price: 699, oldPrice: 899, rating: '4.5', tag: 'ECO PICK', color: 'rose', icon: '🧴' }
];

const money = (amount) => new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR', maximumFractionDigits: 0 }).format(amount);

export default function App() {
  const [category, setCategory] = useState('All');
  const [search, setSearch] = useState('');
  const [cart, setCart] = useState([]);
  const [notice, setNotice] = useState('');

  const visibleProducts = useMemo(() => products.filter((product) => {
    const matchesCategory = category === 'All' || product.category === category;
    const matchesSearch = product.name.toLowerCase().includes(search.toLowerCase());
    return matchesCategory && matchesSearch;
  }), [category, search]);

  const cartCount = cart.reduce((total, item) => total + item.quantity, 0);
  const subtotal = cart.reduce((total, item) => total + item.price * item.quantity, 0);

  function addToCart(product) {
    setCart((current) => current.some((item) => item.id === product.id)
      ? current.map((item) => item.id === product.id ? { ...item, quantity: item.quantity + 1 } : item)
      : [...current, { ...product, quantity: 1 }]);
    setNotice(product.name + ' added to your bag');
    window.setTimeout(() => setNotice(''), 2200);
  }

  return (
    <div className="app-shell">
      <div className="announcement">A little something extra: free delivery on orders over ₹1,999</div>
      <header className="site-header">
        <a className="brand" href="#" aria-label="ShopSphere home"><span className="brand-mark">S</span> shopsphere<span className="brand-dot">.</span></a>
        <nav aria-label="Main navigation"><a href="#collection">Shop</a><a href="#story">Our story</a><a href="#footer">Support</a></nav>
        <a className="bag-button" href="#bag" aria-label={`Shopping bag with ${cartCount} items`}>Bag <span>{cartCount}</span></a>
      </header>

      <main>
        <section className="hero" id="story">
          <div className="hero-copy">
            <p className="eyebrow">THE EVERYDAY EDIT · 2026</p>
            <h1>Good things.<br /><em>Better living.</em></h1>
            <p className="hero-description">Thoughtful finds for your everyday rituals. Discover useful design, lovely details and little upgrades that make a difference.</p>
            <a className="primary-button" href="#collection">Explore the collection <span>↗</span></a>
            <div className="hero-note"><span className="note-stars">★★★★★</span> Loved by everyday explorers</div>
          </div>
          <div className="hero-art" aria-label="Decorative product illustration">
            <div className="sun-shape" />
            <div className="art-card art-card-one">✳<small>MADE FOR<br />YOUR MOMENTS</small></div>
            <div className="art-product">S<span>®</span></div>
            <div className="art-caption">LESS, BUT LOVELIER.</div>
          </div>
        </section>

        <section className="collection section-wrap" id="collection">
          <div className="section-heading">
            <div><p className="eyebrow">A GOOD PLACE TO START</p><h2>Find your <em>favourite.</em></h2></div>
            <label className="search-box"><span>⌕</span><input aria-label="Search products" placeholder="Search the edit" value={search} onChange={(event) => setSearch(event.target.value)} /></label>
          </div>
          <div className="filters" aria-label="Filter products">
            {['All', 'Tech', 'Lifestyle', 'Home'].map((item) => <button key={item} className={category === item ? 'filter active' : 'filter'} onClick={() => setCategory(item)}>{item}</button>)}
            <span className="result-count">{visibleProducts.length} pieces</span>
          </div>
          <div className="product-grid">
            {visibleProducts.map((product) => <article className="product-card" key={product.id}>
              <div className={`product-art ${product.color}`}><span className="product-tag">{product.tag}</span><span className="product-emoji" aria-hidden="true">{product.icon}</span><span className="art-index">0{product.id}</span></div>
              <div className="product-info"><div><h3>{product.name}</h3><p>{product.category} · <span className="rating">★ {product.rating}</span></p></div><strong>{money(product.price)}</strong></div>
              <div className="product-bottom"><span className="old-price">{money(product.oldPrice)}</span><button className="add-button" onClick={() => addToCart(product)}>Add to bag <span>＋</span></button></div>
            </article>)}
            {visibleProducts.length === 0 && <div className="empty-state">No matches yet. Try another search or category.</div>}
          </div>
        </section>

        <section className="promise-strip"><div><span>✳</span><strong>Thoughtful design</strong><small>Made to be useful</small></div><div><span>↗</span><strong>Easy everyday</strong><small>Simple, considered choices</small></div><div><span>♡</span><strong>Here to help</strong><small>Friendly support, always</small></div></section>

        <section className="bag-section section-wrap" id="bag">
          <div><p className="eyebrow">YOUR PICKS</p><h2>Your shopping <em>bag.</em></h2></div>
          {cart.length === 0 ? <p className="bag-empty">Your bag is taking a little break. Add something you love.</p> : <div className="bag-summary">
            {cart.map((item) => <div className="bag-line" key={item.id}><span>{item.icon} {item.name} × {item.quantity}</span><strong>{money(item.price * item.quantity)}</strong></div>)}
            <div className="bag-total"><span>Subtotal</span><strong>{money(subtotal)}</strong></div>
            <p className="checkout-note">Demo storefront only — checkout and payments are not connected.</p>
          </div>}
        </section>
      </main>
      <footer id="footer"><a className="brand footer-brand" href="#"><span className="brand-mark">S</span> shopsphere<span className="brand-dot">.</span></a><span>Designed as a React portfolio demo by Prakash Vishwakarma.</span><span>© 2026 ShopSphere</span></footer>
      {notice && <div className="toast" role="status">{notice}</div>}
    </div>
  );
}