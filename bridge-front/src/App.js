import React, { useState } from 'react';
import { jsPDF } from "jspdf";

function App() {
  const [formData, setFormData] = useState({
    cliente: '',
    valor: '',
    tipo: 'NOTA',
    formato: 'PDF'
  });
  const [resultado, setResultado] = useState('');

  const gerarDocumento = async () => {
    try {
      const response = await fetch('http://localhost:8080/api/documentos/gerar', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(formData)
      });

      const texto = await response.text();
      setResultado(texto);
    } catch (error) {
      setResultado("Erro: O Back-end (Java) está ligado? " + error.message);
    }
  };

  const baixarArquivo = () => {
    if (!resultado) return;

    const extensao = formData.formato.toLowerCase();


    if (extensao === 'pdf') {
      const doc = new jsPDF();

      doc.setFontSize(10);

      const linhasFormatadas = doc.splitTextToSize(resultado, 180);

      doc.text(linhasFormatadas, 10, 20);

      doc.save(`documento_${formData.tipo}.pdf`);
      return;
    }


    const blob = new Blob([resultado], { type: 'text/plain' });
    const url = window.URL.createObjectURL(blob);
    const link = document.createElement('a');

    link.href = url;
    link.download = `documento_${formData.tipo}.${extensao}`;
    link.click();
  };

  return (
      <div style={{ padding: '40px', fontFamily: 'Segoe UI, Tahoma, Geneva, Verdana, sans-serif', backgroundColor: '#f0f2f5', minHeight: '100vh' }}>
        <div style={{ maxWidth: '600px', margin: '0 auto', background: 'white', padding: '30px', borderRadius: '12px', boxShadow: '0 4px 6px rgba(0,0,0,0.1)' }}>
          <h1 style={{ color: '#1a73e8', textAlign: 'center' }}>Bridge Generator 🚀</h1>

          <div style={{ marginBottom: '15px' }}>
            <label style={{ display: 'block', fontWeight: 'bold' }}>Nome do Cliente:</label>
            <input style={{ width: '100%', padding: '10px', borderRadius: '6px', border: '1px solid #ccc' }}
                   type="text" placeholder="Ex: Valério Brandão"
                   onChange={e => setFormData({...formData, cliente: e.target.value})} />
          </div>

          <div style={{ marginBottom: '15px' }}>
            <label style={{ display: 'block', fontWeight: 'bold' }}>Valor (R$):</label>
            <input style={{ width: '100%', padding: '10px', borderRadius: '6px', border: '1px solid #ccc' }}
                   type="number" placeholder="0.00"
                   onChange={e => setFormData({...formData, valor: e.target.value || 0})} />
          </div>

          <div style={{ display: 'flex', gap: '10px', marginBottom: '20px' }}>
            <div style={{ flex: 1 }}>
              <label style={{ display: 'block', fontWeight: 'bold' }}>Documento:</label>
              <select style={{ width: '100%', padding: '10px', borderRadius: '6px' }}
                      onChange={e => setFormData({...formData, tipo: e.target.value})}>
                <option value="NOTA">Nota Fiscal</option>
                <option value="PROPOSTA">Proposta Comercial</option>
                <option value="RELATORIO">Relatório Gerencial</option>
                <option value="CONTRATO">Contrato Simplificado</option>
              </select>
            </div>

            <div style={{ flex: 1 }}>
              <label style={{ display: 'block', fontWeight: 'bold' }}>Formato:</label>
              <select style={{ width: '100%', padding: '10px', borderRadius: '6px' }}
                      onChange={e => setFormData({...formData, formato: e.target.value})}>
                <option value="PDF">PDF</option>
                <option value="JSON">JSON</option>
                <option value="HTML">HTML</option>
                <option value="TXT">TXT</option>
              </select>
            </div>
          </div>

          <button onClick={gerarDocumento}
                  style={{ width: '100%', padding: '15px', backgroundColor: '#1a73e8', color: 'white', border: 'none', borderRadius: '8px', fontSize: '16px', fontWeight: 'bold', cursor: 'pointer', marginBottom: '10px' }}>
            GERAR DOCUMENTO
          </button>

          <button onClick={baixarArquivo} disabled={!resultado}
                  style={{ width: '100%', padding: '15px', backgroundColor: resultado ? '#34a853' : '#cccccc', color: 'white', border: 'none', borderRadius: '8px', fontSize: '16px', fontWeight: 'bold', cursor: resultado ? 'pointer' : 'not-allowed' }}>
            ⬇️ BAIXAR ARQUIVO .{formData.formato}
          </button>

          {resultado && (
              <div style={{ marginTop: '30px' }}>
                <h3 style={{ borderBottom: '2px solid #1a73e8', paddingBottom: '5px' }}>Resultado do Processamento:</h3>
                <pre style={{ backgroundColor: '#2d2d2d', color: '#61dafb', padding: '20px', borderRadius: '8px', overflowX: 'auto', whiteSpace: 'pre-wrap' }}>
              {resultado}
            </pre>
              </div>
          )}
        </div>
      </div>
  );
}

export default App;