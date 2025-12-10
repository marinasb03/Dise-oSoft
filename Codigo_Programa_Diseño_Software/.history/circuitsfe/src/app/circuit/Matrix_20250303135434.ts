export class Matrix{
    values : number[][]
    constructor(inputQubits : number, outputQubits : number){     
        this.values = []
        let rows = Math.pow(2, inputQubits)
        let cols = inputQubits + outputQubits
        for(let i = 0; i < rows; i++){
            this.addRow(i, cols)
        }
        
    }
    addRow(index: number, cols: number) {
        throw new Error("Method not implemented.")
    }
}
