import { Injectable } from '@angular/core';
import { Matrix } from './circuit/Matrix';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import{HttpClientMo} from '@angular/common/http'

@Injectable({
  providedIn: 'root'
})
export class CircuitService {
  

  constructor(private http: HttpClient) { }

  generateCode(outputQubits: number, matrix?: Matrix) {
    let body ={
      outputQubits: outputQubits,
      table : matrix
    }
    return this.http.post("http://localhost:8080/circuits/generateCode", body)
  }
}
