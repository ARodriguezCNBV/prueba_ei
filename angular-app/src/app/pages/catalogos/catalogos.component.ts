import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { CatalogoService } from '../../services/catalogo.service';
import { Subject } from 'rxjs';
import { debounceTime, distinctUntilChanged, switchMap } from 'rxjs/operators';

@Component({
  selector: 'app-catalogos',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './catalogos.component.html',
  styleUrls: ['./catalogos.component.css']
})
export class CatalogosComponent implements OnInit {
  // ── Estado de cambio ──────────────────────────────
  estadoInput = '';
  estadoSugerencias: string[] = [];
  estadoSeleccionado = '';
  mostrarSugerenciasEstado = false;

  private estadoSearch$ = new Subject<string>();

  // ── Periodo ───────────────────────────────────────
  periodoInput = '';
  periodoSugerencias: string[] = [];
  periodoSeleccionado = '';
  mostrarSugerenciasPeriodo = false;

  private periodoSearch$ = new Subject<string>();

  constructor(
    private catalogoService: CatalogoService,
    private router: Router
  ) {}

  ngOnInit(): void {

    // Autocompletado de Estado de Cambio con debounce
    this.estadoSearch$
      .pipe(
        debounceTime(250),
        distinctUntilChanged(),
        switchMap(query => this.catalogoService.getEstadosCambio(query || undefined))
      )
      .subscribe(data => {
        this.estadoSugerencias = data;
        this.mostrarSugerenciasEstado = data.length > 0;
      });

    // Autocompletado de Periodo con debounce
    this.periodoSearch$
      .pipe(
        debounceTime(250),
        distinctUntilChanged(),
        switchMap(query => this.catalogoService.getPeriodos(query || undefined))
      )
      .subscribe(data => {
        this.periodoSugerencias = data;
        this.mostrarSugerenciasPeriodo = data.length > 0;
      });
  }

  // ── Métodos Estado de Cambio ──────────────────────

  onEstadoInput(): void {
    this.estadoSeleccionado = '';
    this.estadoSearch$.next(this.estadoInput);
  }

  seleccionarEstado(valor: string): void {
    this.estadoInput = valor;
    this.estadoSeleccionado = valor;
    this.mostrarSugerenciasEstado = false;
  }

  ocultarSugerenciasEstado(): void {
    setTimeout(() => { this.mostrarSugerenciasEstado = false; }, 200);
  }

  // ── Métodos Periodo ───────────────────────────────

  onPeriodoInput(): void {
    this.periodoSeleccionado = '';
    this.periodoSearch$.next(this.periodoInput);
  }

  seleccionarPeriodo(valor: string): void {
    this.periodoInput = valor;
    this.periodoSeleccionado = valor;
    this.mostrarSugerenciasPeriodo = false;
  }

  ocultarSugerenciasPeriodo(): void {
    setTimeout(() => { this.mostrarSugerenciasPeriodo = false; }, 200);
  }

  // ── Cerrar sesión ─────────────────────────────────

  logout(): void {
    sessionStorage.removeItem('isLoggedIn');
    this.router.navigate(['/login']);
  }
  
}
