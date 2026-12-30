import { Component } from '@angular/core';

class Team {
  constructor(
    public teamId: number,
    public teamName: string,
    public location: string,
    public ownerName: string,
    public establishmentYear: number
  ) {}
}

@Component({
  selector: 'app-teamsample',
  standalone: true,
  imports: [],
  templateUrl: './teamsample.component.html',
  styleUrls: ['./teamsample.component.scss']
})
export class TeamSampleComponent {

  team: Team = new Team(
    1,
    'Chennai Super Kings',
    'Chennai',
    'Chennai Super Kings Cricket Limited',
    2008
  );

}