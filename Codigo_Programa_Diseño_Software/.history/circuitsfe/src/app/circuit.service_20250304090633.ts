import { Injectable } from '@angular/core';
import { Matrix } from './circuit/Matrix';

@Injectable({
  providedIn: 'root'
})
export class CircuitService {
  generateCode(outputQubits: number, matrix?: Matrix | undefined) {
    
  }

  constructor() { }
}
