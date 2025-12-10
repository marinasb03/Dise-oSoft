import { Injectable } from '@angular/core';
import { Matrix } from './circuit/Matrix';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class CircuitService {
  generateCode(outputQubits: number, matrix?: Matrix) {

    
  }

  constructor(private http: HttpClient) { }
}
