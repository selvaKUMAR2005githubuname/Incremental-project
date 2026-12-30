import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';

import { CricketerArrayComponent } from './components/cricketerarray/cricketerarray.component';

@NgModule({
  declarations: [
    CricketerArrayComponent
  ],

  imports: [
    CommonModule,
    ReactiveFormsModule,
    HttpClientModule
  ],

  exports: [
    CricketerArrayComponent
  ]
})
export class IplModule {}