import { Component, OnInit } from '@angular/core';
import { Cricketer } from '../cricketersample/cricketersample.component';

@Component({
  selector: 'app-cricketerarray',
  templateUrl: './cricketerarray.component.html',
  styleUrls: ['./cricketerarray.component.scss']
})
export class CricketerArrayComponent implements OnInit {

  cricketers: Cricketer[] = [];

  showCricketers: boolean = true;

  constructor() {}

  ngOnInit(): void {
    this.cricketers = [
      new Cricketer(
        101, 1, 'Virat Kohli', 36,
        'Indian', 15, 'Batsman', 25000, 8
      ),
      new Cricketer(
        102, 2, 'Rohit Sharma', 37,
        'Indian', 17, 'Batsman', 19000, 10
      ),
      new Cricketer(
        103, 3, 'Jasprit Bumrah', 31,
        'Indian', 10, 'Bowler', 500, 400
      )
    ];
  }

  toggleCricketers(): void {
    this.showCricketers = !this.showCricketers;
  }

}