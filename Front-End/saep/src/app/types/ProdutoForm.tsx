export interface ProdutoForm {
  id?:Number;
  nome: string;
  descricao: string;
  precoCusto: number | string;
  precoVenda: number | string;
  estoqueMinimo: number | string;
  marca: string;
  modelo: string;
  uniMedida: string;
  categoria: string;
}
