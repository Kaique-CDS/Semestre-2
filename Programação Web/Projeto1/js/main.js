(function(){
  // Classe Pessoa
  function Pessoa(nome, idade, altura, profissao) {
    this.id = gerarId();
    this.nome = String(nome).trim();
    this.idade = Number(idade);
    this.altura = Number(altura);
    this.profissao = String(profissao).trim();
  }
  function gerarId(){ return Date.now().toString(36) + Math.random().toString(36).slice(2,6); }
  Pessoa.prototype.toJSON = function(){ return { id:this.id, nome:this.nome, idade:this.idade, altura:this.altura, profissao:this.profissao }; };
  Pessoa.from = function(obj){ var p = new Pessoa(obj.nome||'', obj.idade||0, obj.altura||0, obj.profissao||''); p.id = obj.id || p.id; return p; };

  // Storage
  var KEY = 'pessoas_sem_modulos_v1';
  function carregar(){ try{ return JSON.parse(localStorage.getItem(KEY)) || []; }catch(e){ return []; } }
  function salvar(arr){ localStorage.setItem(KEY, JSON.stringify(arr)); }
  function limpar(){ localStorage.removeItem(KEY); }

  // DOM
  $(function(){
    var $form = $('#formPessoa');
    var $nome = $('#nome'), $idade = $('#idade'), $altura = $('#altura'), $profissao = $('#profissao');
    var $lista = $('#listaPessoas'), $empty = $('#semRegistros'), $editar = $('#indexEditar');
    var $btnCarregar = $('#btnCarregar'), $btnLimpar = $('#btnLimpar'), $btnExcluirTodos = $('#btnExcluirTodos'), $toggleTema = $('#toggleTema');

    render();

    $form.on('submit', function(e){
      e.preventDefault();
      if(!validar()) { alert('Preencha corretamente os campos.'); return; }
      var dados = carregar();
      var idx = Number($editar.val());
      if(idx >= 0){
        // atualizar
        var old = dados[idx];
        var novo = Pessoa.from({ id: old.id, nome:$nome.val(), idade:$idade.val(), altura:$altura.val(), profissao:$profissao.val() });
        novo.id = old.id;
        dados[idx] = novo.toJSON();
        alert('Registro atualizado!');
      } else {
        var p = new Pessoa($nome.val(), $idade.val(), $altura.val(), $profissao.val());
        dados.push(p.toJSON());
        alert('Pessoa cadastrada!');
      }
      salvar(dados);
      $form[0].reset();
      $editar.val(-1);
      render();
    });

    $btnCarregar.on('click', function(){
      var dados = carregar();
      if(!dados.length) { alert('Nenhum registro salvo.'); return; }
      var p = dados[0];
      $nome.val(p.nome); $idade.val(p.idade); $altura.val(p.altura); $profissao.val(p.profissao);
      alert('Primeiro registro carregado no formulário.');
    });

    $btnLimpar.on('click', function(){ $form[0].reset(); $editar.val(-1); });

    $btnExcluirTodos.on('click', function(){
      if(!confirm('Deseja realmente excluir TODOS os registros?')) return;
      limpar();
      render();
    });

    function validar(){
      if(!$nome.val().trim()) return false;
      if(!$profissao.val().trim()) return false;
      if(!$idade.val() || Number($idade.val()) < 0) return false;
      if(!$altura.val() || Number($altura.val()) <= 0) return false;
      return true;
    }

    function render(){
      var dados = carregar();
      $lista.empty();
      if(!dados.length){ $empty.show(); return; }
      $empty.hide();
      dados.forEach(function(p,i){
        var $item = $('<div class="card-item"></div>');
        var $left = $('<div><strong>'+escapeHtml(p.nome)+'</strong><br><small>'+escapeHtml(String(p.idade))+' anos • '+escapeHtml(String(p.altura))+'m • '+escapeHtml(p.profissao)+'</small></div>');
        var $actions = $('<div class="card-actions"></div>');
        var $edit = $('<button class="btn primary">Editar</button>');
        var $del = $('<button class="btn danger">Excluir</button>');
        $actions.append($edit).append($del);
        $item.append($left).append($actions);
        // eventos
        $edit.on('click', function(){
          $editar.val(i);
          $nome.val(p.nome); $idade.val(p.idade); $altura.val(p.altura); $profissao.val(p.profissao);
          $('html,body').animate({scrollTop:0},300);
        });
        $del.on('click', function(){
          if(!confirm('Excluir este registro?')) return;
          var arr = carregar();
          arr.splice(i,1);
          salvar(arr);
          render();
        });
        $lista.append($item);
      });
    }

    // tema
    var tema = localStorage.getItem('tema') || 'claro';
    document.documentElement.setAttribute('data-tema', tema);
    $toggleTema.prop('checked', tema === 'escuro');
    $toggleTema.on('change', function(){
      var novo = this.checked ? 'escuro' : 'claro';
      document.documentElement.setAttribute('data-tema', novo);
      localStorage.setItem('tema', novo);
    });

  
    function escapeHtml(s){ return String(s).replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;').replace(/"/g,'&quot;'); }
  });
})();