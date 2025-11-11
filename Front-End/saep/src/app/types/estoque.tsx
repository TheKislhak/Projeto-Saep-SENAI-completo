export interface Estoque {
  id: number;
  localizacao: string;
  quantidade: number;
  produto: { 
    id: number;
    nome?: string; 
  };
  ultimaMovimentacao?: Movimentacao | null; // Adicione esta linha
}

export interface Movimentacao {
  tipo: 'ENTRADA' | 'SAIDA';
  quantidade: number;
}