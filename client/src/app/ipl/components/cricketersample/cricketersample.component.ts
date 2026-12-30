import { Component } from '@angular/core';

export class Cricketer {
  constructor(
    public cricketerId: number,
    public teamId: number,
    public cricketerName: string,
    public age: number,
    public nationality: string,
    public experience: number,
    public role: string,
    public totalRuns: number,
    public totalWickets: number
  ) {}
}

@Component({
  selector: 'app-cricketersample',
  standalone: true,
  imports: [],
  templateUrl: './cricketersample.component.html',
  styleUrls: ['./cricketersample.component.scss']
})
export class CricketerSampleComponent {

  cricketer: Cricketer = new Cricketer(
    101,
    1,
    'MS Dhoni',
    43,
    'Indian',
    20,
    'Wicket Keeper Batsman',
    5243,
    0
  );

}