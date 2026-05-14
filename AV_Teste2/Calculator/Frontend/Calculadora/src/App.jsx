import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './Calculadora.css';

const Calculadora = () => {
  const [v1, setV1] = useState('');
  const [v2, setV2] = useState('');
  const [operacao, setOperacao] = useState('soma');
  const [historico, setHistorico] = useState([]);
  const [resultadoAtual, setResultadoAtual] = useState(null);

  const API_URL = "http://localhost:8080/api/calculadora";

  // Carregar histórico ao iniciar
  useEffect(() => {
    carregarHistorico();
  }, []);

  const carregarHistorico = async () => {
    try {
      const res = await axios.get(`${API_URL}/logs`);
      setHistorico(res.data);
    } catch (err) {
      console.error("Erro ao buscar histórico", err);
    }
  };

  const executarCalculo = async (opOverride) => {
    try {
      const op = opOverride || operacao;
      const params = { v1, v2, tipo: op };
      const res = await axios.get(`${API_URL}/executar`, { params });
      setResultadoAtual(res.data);
      carregarHistorico();
      setV1('');
      setV2('');
    } catch (err) {
      alert("Erro ao processar cálculo");
    }
  };

  const handleButtonClick = (op) => {
     setOperacao(op);
     executarCalculo(op);
   };

   const limparLogs = async () => {
     if (window.confirm("Deseja apagar todo o histórico?")) {
       await axios.delete(`${API_URL}/limpar-tudo`);
       carregarHistorico();
       setResultadoAtual(null);
     }
   };

  return (
    <div className="container-app">
      <header className="header">
        <h1>Calculadora Cloud</h1>
      </header>

      <main className="main-content">
        <section className="calc-card">
          <div className="input-group">
            <input
              type="number"
              placeholder="Valor 1"
              value={v1}
              onChange={(e) => setV1(e.target.value)}
            />
            <input
              type="number"
              placeholder="Valor 2"
              value={v2}
              onChange={(e) => setV2(e.target.value)}
              disabled={operacao === 'raiz'}
            />
          </div>

          <div className="button-grid">
            <button onClick={() => handleButtonClick('soma')} className="btn-op">+</button>
            <button onClick={() => handleButtonClick('subtracao')} className="btn-op">-</button>
            <button onClick={() => handleButtonClick('multiplicacao')} className="btn-op">×</button>
            <button onClick={() => handleButtonClick('divisao')} className="btn-op">÷</button>
            <button onClick={() => handleButtonClick('potenciacao')} className="btn-op">xʸ</button>
            <button onClick={() => handleButtonClick('raiz')} className="btn-op">√</button>
            <button onClick={() => handleButtonClick('porcentagem')} className="btn-op">%</button>
          </div>

          {resultadoAtual && (
            <div className={`result-box ${resultadoAtual.mensagemErro ? 'error' : 'success'}`}>
              {resultadoAtual.mensagemErro
                ? resultadoAtual.mensagemErro
                : `Resultado: ${resultadoAtual.valorResultante}`}
            </div>
          )}
        </section>

        <section className="history-section">
          <div className="history-header">
            <h3>Histórico de Operações</h3>
            <button onClick={limparLogs} className="btn-clear">Limpar Tudo</button>
          </div>
          <div className="table-wrapper">
            <table>
              <thead>
                <tr>
                  <th>Operação</th>
                  <th>Valores</th>
                  <th>Resultado</th>
                  <th>Data</th>
                </tr>
              </thead>
              <tbody>
                {historico.map((item) => (
                  <tr key={item.id}>
                    <td className="op-name">{item.tipoOperacao}</td>
                    <td>{item.primeiroValor} {item.segundoValor ? `e ${item.segundoValor}` : ''}</td>
                    <td className={item.mensagemErro ? 'txt-error' : 'txt-success'}>
                      {item.mensagemErro || item.valorResultante}
                    </td>
                    <td>{new Date(item.instante).toLocaleString()}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </section>
      </main>
    </div>
  );
};

export default Calculadora;