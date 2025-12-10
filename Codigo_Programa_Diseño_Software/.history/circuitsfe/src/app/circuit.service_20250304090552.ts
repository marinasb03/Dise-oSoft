import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class CircuitService {
  generateCode(outputQubits: number, matrix: import("./circuit/Matrix").Matrix | undefined) {
    throw new Error('Method not implemented.');
  }

  constructor() { }
}
