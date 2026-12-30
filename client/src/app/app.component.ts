import { Component } from '@angular/core';
import { TeamSampleComponent } from './ipl/components/teamsample/teamsample.component';
import { CricketerSampleComponent } from './ipl/components/cricketersample/cricketersample.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    TeamSampleComponent,
    CricketerSampleComponent
  ],
  templateUrl: './app.component.html',
  styleUrls:['./app.component.scss']
})
export class AppComponent {
  title = 'IPL Application';
}