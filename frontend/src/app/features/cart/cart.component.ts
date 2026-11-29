import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../core/services/api.service';
import { CartItem } from '../../shared/models/cart.model';

@Component({
  standalone: true,
  imports: [CommonModule],
  templateUrl: './cart.component.html',
  styleUrl: './cart.component.css'
})
export class CartComponent implements OnInit {
  cart: CartItem[] = [];
  message = '';
  readonly userId = 1;

  constructor(private api: ApiService) {}

  ngOnInit(): void {
    this.loadCart();
  }

  loadCart(): void {
    this.api.get<CartItem[]>(`/api/cart/user/${this.userId}`).subscribe({
      next: cart => this.cart = cart,
      error: () => this.message = 'Unable to load cart'
    });
  }

  checkout(): void {
    this.api.post('/api/orders/checkout', { userId: this.userId }).subscribe({
      next: () => { this.cart = []; this.message = 'Order created successfully'; },
      error: error => this.message = error.error?.message || 'Checkout failed'
    });
  }

  get total(): number {
    return this.cart.reduce((sum, item) => sum + item.subtotal, 0);
  }
}
