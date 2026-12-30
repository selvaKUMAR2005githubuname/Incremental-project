import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Cricketer } from '../cricketersample/cricketersample.component';
 
@Component({
  selector: 'app-cricketerdetails',
  templateUrl: './cricketerdetails.component.html'
})
export class CricketerDetailsComponent implements OnInit {
 
  cricketerId: string = '';
  role: string = '';
 
  cricketer: Cricketer | undefined;
 
  cricketers: Cricketer[] = [
    new Cricketer(
      1,
      1,
      'Virat Kohli',
      36,
      'Indian',
      15,
      'Batsman',
      25000,
      8
    ),
 
    new Cricketer(
      2,
      2,
      'Rohit Sharma',
      37,
      'Indian',
      17,
      'Batsman',
      19000,
      10
    ),
 
    new Cricketer(
      3,
      3,
      'Jasprit Bumrah',
      31,
      'Indian',
      10,
      'Bowler',
      500,
      400
    )
  ];
 
  constructor(private route: ActivatedRoute) {}
 
  ngOnInit(): void {
 
    this.cricketerId =
      this.route.snapshot.paramMap.get('id') || '';
 
    this.role =
      this.route.snapshot.queryParamMap.get('role') || '';
 
    this.cricketer = this.cricketers.find(
      c => String(c.cricketerId) === this.cricketerId
    );
  }
}