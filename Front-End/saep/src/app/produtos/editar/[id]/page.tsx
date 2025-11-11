'use client'

import { use } from 'react';
import NavBar from '../../../components/navbar';
import FormularioProduto from '../../../components/FormularioProduto';
import { withAuth } from '../../../components/withAuth';

function PaginaEdicao(params: Promise<{ id: string }>) {
  
  const resolvedParams = use(params);

  return (
    <section className='h-screen'>
      <NavBar texto={"Edição de Produto"} />
      <FormularioProduto id={resolvedParams.id} />
    </section>
  );
}

export default withAuth(PaginaEdicao);