export class Matrix{
    values : number[][]
    constructor(inputQubits : number, outputQubits : number){     
        this.values = []
        let rows = Math.pow(2, inputQubits)
        let cols = inputQubits + outputQubits
        
    }
}
