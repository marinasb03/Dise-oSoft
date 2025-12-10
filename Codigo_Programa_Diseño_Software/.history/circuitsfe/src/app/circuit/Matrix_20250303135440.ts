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
        let row = []
        for(let i = 0; i < cols; i++){
            row.push(0)
        }
        this.values.push(row)
    }
}
