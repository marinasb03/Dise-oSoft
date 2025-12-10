import { Component } from '@angular/core';

@Component({
  selector: 'app-circuit',
  standalone: false,
  templateUrl: './circuit.component.html',
  styleUrl: './circuit.component.css'
})
export class CircuitComponent {
  inputQubits? : number //Con interrogación 
  outputQubits? : number
  buildMatrix(){
    //TODO
  }

}
