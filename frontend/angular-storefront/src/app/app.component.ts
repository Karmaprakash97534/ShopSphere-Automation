import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

type Product = { id: number; name: string; category: string; price: number; rating: string; icon: string; tone: string; };

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.component.html'
})
export class AppComponent {
  readonly categories = ['All', 'Tech', 'Lifestyle', 'Home'];
  readonly products: Product[] = [
    { id: 1, name: 'Studio Headphones', category: 'Tech', price: 2499, rating: '4.8', icon: '🎧', tone: 'lavender' },
    { id: 2, name: 'Everyday Backpack', category: 'Lifestyle', price: 1899, rating: '4.7', icon: '🎒', tone: 'sand' },
    { id: 3, name: 'Smart Watch Active', category: 'Tech', price: 3499, rating: '4.9', icon: '⌚', tone: 'mint' },
    { id: 4, name: 'Ceramic Coffee Set', category: 'Home', price: 999, rating: '4.6', icon: '☕', tone: 'peach' },
    { id: 5, name: 'Minimal Desk Lamp', category: 'Home', price: 1599, rating: '4.8', icon: '💡', tone: 'blue' },
    { id: 6, name: 'Travel Bottle', category: 'Lifestyle', price: 699, rating: '4.5', icon: '🧴', tone: 'rose' }
  ];
  selectedCategory = 'All';
  searchTerm = '';
  cart: Product[] = [];

  get filteredProducts(): Product[] {
    return this.products.filter((product) =>
      (this.selectedCategory === 'All' || product.category === this.selectedCategory) &&
      product.name.toLowerCase().includes(this.searchTerm.toLowerCase())
    );
  }

  get cartTotal(): number {
    return this.cart.reduce((total, product) => total + product.price, 0);
  }

  addToCart(product: Product): void {
    this.cart = [...this.cart, product];
  }

  formatPrice(price: number): string {
    return new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR', maximumFractionDigits: 0 }).format(price);
  }
}