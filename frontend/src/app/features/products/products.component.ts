import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ApiService } from '../../core/services/api.service';
import { Product } from '../../shared/models/product.model';

@Component({
  standalone: true,
  imports: [CommonModule],
  templateUrl: './products.component.html',
  styleUrl: './products.component.css'
})
export class ProductsComponent implements OnInit {
  products: Product[] = [];
  message = '';

  constructor(private api: ApiService) {}

  ngOnInit(): void {
    this.api.get<Product[]>('/api/products').subscribe({
      next: products => this.products = products,
      error: () => this.message = 'Unable to load products. Is the Eureka, gateway, and product services running?'
    });
  }

  addToCart(product: Product): void {
    this.api.post('/api/cart', { userId: 1, productId: product.id, quantity: 1 }).subscribe({
      next: () => this.message = `${product.name} added to cart`,
      error: error => this.message = error.error?.message || 'Unable to add product to cart'
    });
  }
}
