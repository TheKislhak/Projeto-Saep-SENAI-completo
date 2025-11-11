'use client';

import { useState } from 'react';
import NavBar from '../components/navbar';
import { withAuth } from '../components/withAuth';
import { useProdutos } from '../hooks/useProdutos';

function PaginaProdutos() {
    const { produtos, handleDelete, handleAdd, handleEdit } = useProdutos();
    const [termoBusca, setTermoBusca] = useState('');

    const produtosFiltrados = produtos.filter((produto) =>
        produto.nome.toLowerCase().includes(termoBusca.toLowerCase())
    );

    return (
        <section>
            <NavBar texto={"Produtos"} />
            <section className="container mx-auto p-4">
                <section className="flex justify-between items-center mb-4">
                    <h1 className="text-2xl font-bold">Produtos</h1>
                    <button
                        onClick={handleAdd}
                        className="bg-blue-600 text-white rounded-full w-12 h-12 text-2xl"
                    >
                        +
                    </button>
                </section>

                {/* Barra de pesquisa */}
                <section className="mb-4">
                    <input
                        type="text"
                        placeholder="Pesquisar produto..."
                        value={termoBusca}
                        onChange={(e) => setTermoBusca(e.target.value)}
                        className="w-full border border-gray-300 rounded-md p-2 focus:outline-none focus:ring-2 focus:ring-blue-500"
                    />
                </section>

                <section className="bg-white shadow-md rounded-lg overflow-x-auto">
                    <table className="min-w-full">
                        <thead className="bg-gray-100">
                            <tr>
                                <th className="py-3 px-4 text-left">Nome</th>
                                <th className="py-3 px-4 text-left">Preço Custo</th>
                                <th className="py-3 px-4 text-left">Preço Vendas</th>
                                <th className="py-3 px-4 text-left">Estoque Mínimo</th>
                                <th className="py-3 px-4 text-left">Marca</th>
                                <th className="py-3 px-4 text-left">Modelo</th>
                                <th className="py-3 px-4 text-left">Unidade de Medida</th>
                                <th className="py-3 px-4 text-left">Categoria</th>
                                <th className="py-3 px-4 text-right">Ação</th>
                            </tr>
                        </thead>
                        <tbody>
                            {produtosFiltrados.map((produto) => (
                                <tr key={produto.id} className="border-t hover:bg-gray-50">
                                    <td className="py-3 px-4">{produto.nome}</td>
                                    <td className="py-3 px-4">R$ {produto.precoCusto}</td>
                                    <td className="py-3 px-4">R$ {produto.precoVenda}</td>
                                    <td className="py-3 px-4">{produto.estoqueMinimo}</td>
                                    <td className="py-3 px-4">{produto.marca}</td>
                                    <td className="py-3 px-4">{produto.modelo}</td>
                                    <td className="py-3 px-4">{produto.uniMedida}</td>
                                    <td className="py-3 px-4">{produto.categoria}</td>
                                    <td className="py-3 px-4 text-right">
                                        <button
                                            onClick={() => handleEdit(produto.id)}
                                            className="text-blue-500 font-semibold mr-4"
                                        >
                                            Editar
                                        </button>
                                        <button
                                            onClick={() => handleDelete(produto.id)}
                                            className="text-red-500 font-semibold"
                                        >
                                            Excluir
                                        </button>
                                    </td>
                                </tr>
                            ))}
                            {produtosFiltrados.length === 0 && (
                                <tr>
                                    <td colSpan={9} className="text-center py-4 text-gray-500">
                                        Nenhum produto encontrado.
                                    </td>
                                </tr>
                            )}
                        </tbody>
                    </table>
                </section>
            </section>
        </section>
    );
}

export default withAuth(PaginaProdutos);
