DROP TABLE IF EXISTS Redacao;

CREATE TABLE Redacao(
codigo SERIAL PRIMARY KEY,
titulo VARCHAR(100),
texto VARCHAR(8192),
nota FLOAT
);

---------- DADOS ----------

INSERT INTO redacao (titulo, texto, nota) VALUES
('A influência da tecnologia no mercado de trabalho',
 'A automação e a inteligência artificial estão substituindo funções tradicionais, exigindo adaptação e requalificação dos profissionais.',
 8.7),

('O desafio da mobilidade urbana nas grandes cidades',
 'O trânsito caótico e a falta de transporte público eficiente prejudicam a qualidade de vida, exigindo soluções sustentáveis e planejadas.',
 7.9),

('A importância da arte na formação cultural',
 'A arte contribui para a construção da identidade, desperta criatividade e incentiva o pensamento crítico.',
 9.0),

('Mudanças climáticas e responsabilidade social',
 'Os impactos das mudanças climáticas são cada vez mais visíveis, e a ação coletiva é essencial para mitigar danos ambientais.',
 8.2),

('O problema do desemprego juvenil',
 'A falta de oportunidades para jovens ingressarem no mercado de trabalho gera consequências sociais e econômicas graves.',
 7.4),

('Inclusão digital no século XXI',
 'O acesso à internet é essencial para participação social e profissional, mas ainda existe uma grande desigualdade digital.',
 8.5),

('A influência da mídia na formação da opinião pública',
 'Os meios de comunicação moldam percepções sociais, mas também podem manipular informações e reforçar estereótipos.',
 7.8),

('A preservação do patrimônio histórico brasileiro',
 'Manter viva a memória cultural através da preservação do patrimônio histórico é essencial para fortalecer a identidade nacional.',
 8.1),

('Os desafios do sistema prisional no Brasil',
 'A superlotação e a falta de políticas de ressocialização agravam a criminalidade e comprometem a segurança pública.',
 7.2),

('O papel da família na formação do indivíduo',
 'A família é base essencial para valores, afetividade e cidadania, influenciando diretamente na formação do caráter.',
 9.3);