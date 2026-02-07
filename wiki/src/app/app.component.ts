import { Component } from '@angular/core';
import { WikiLayoutComponent } from './components/wiki-layout/wiki-layout.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [WikiLayoutComponent],
  template: '<app-wiki-layout></app-wiki-layout>',
  styles: []
})
export class AppComponent {
  title = 'BitX Wiki';
}
