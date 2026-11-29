package com.conde.danikka.components.EulaPage

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.conde.danikka.ui.theme.DarkText

@Composable
fun EulaText() {
    Column() {
        Text(text = "1. Apresentação e finalidade\n", fontWeight = FontWeight.Bold, color = DarkText )
        Text(text ="Bem-vinda à DevApps. Esta proposta de aplicativo busca apoiar a participação feminina na área de Tecnologia da Informação, aproximando usuárias de informações, iniciativas de formação e oportunidades de desenvolvimento profissional. Estes Termos explicam as regras previstas para a utilização da plataforma e os cuidados necessários para uma experiência respeitosa e segura.", color = DarkText )
        Text(text="O projeto se encontra em contexto acadêmico. Os serviços descritos dependem das funcionalidades efetivamente disponibilizadas em cada versão. Antes de uma publicação ao público, deverá ser incluída a identificação completa da pessoa ou entidade responsável pela plataforma.\n", color = DarkText )
           Spacer(Modifier.height(7.dp))
        Text(text = "2. Cadastro e acesso\n", fontWeight = FontWeight.Bold, color = DarkText )
        Text(text = "Algumas funções poderão exigir a criação de conta. Quando o cadastro estiver disponível, a usuária deverá fornecer informações corretas, manter seus dados atualizados e proteger suas credenciais. Qualquer uso não autorizado da conta deverá ser comunicado pelo canal oficial que vier a ser disponibilizado.", color = DarkText)
        Text(text="Os requisitos de idade e, quando aplicável, de autorização do responsável legal deverão ser definidos de acordo com as funcionalidades reais e a legislação. O aplicativo não deve coletar dados desnecessários para permitir o acesso.\n", color = DarkText )
           Spacer(Modifier.height(7.dp))
        Text(text = "3. Serviços e conteúdos da plataforma\n", fontWeight = FontWeight.Bold, color = DarkText )
        Text(text ="A proposta da DevApps inclui a possibilidade de divulgar conteúdos educativos, cursos, iniciativas de orientação e oportunidades relacionadas à tecnologia. A existência de cada recurso deverá ser confirmada na versão do aplicativo apresentada às usuárias. Informações sobre cursos, vagas ou serviços de terceiros deverão indicar a sua origem, quando disponível, e não significam garantia de inscrição, contratação ou resultados profissionais.", color = DarkText )
        Text(text ="Caso sejam implementados recursos de interação entre usuárias, poderão existir regras adicionais para publicações, mensagens ou compartilhamentos. Essas regras deverão ser apresentadas antes do uso dos recursos correspondentes.\n", color = DarkText )
           Spacer(Modifier.height(7.dp))
        Text(text = "4. Direitos e respeito às usuárias\n", fontWeight = FontWeight.Bold, color = DarkText )
        Text(text ="A DevApps deverá tratar as usuárias com respeito e buscar uma experiência inclusiva, acessível e transparente. Não serão admitidas práticas de humilhação, discriminação, ameaça ou assédio nos espaços sob controle da plataforma. Também deverão ser disponibilizadas informações claras sobre as funcionalidades em uso, alterações importantes e canais de atendimento.\n", color = DarkText )
           Spacer(Modifier.height(7.dp))
        Text(text = "5. Responsabilidades das usuárias\n", fontWeight = FontWeight.Bold, color = DarkText )
        Text(text = "* Respeitar outras pessoas e suas opiniões, sem discriminação ou assédio.\n" +
                    "* Não divulgar dados pessoais de terceiros sem autorização ou outra justificativa legal.\n" +
                    "* Não utilizar o aplicativo para fraudes, ameaças ou tentativas de acesso indevido.\n" +
                    "* Não compartilhar senhas e comunicar indícios de utilização indevida da conta.\n" +
                    "* Ao publicar conteúdos, respeitar direitos autorais e informar dados de maneira responsável.\n", color = DarkText)
           Spacer(Modifier.height(7.dp))
        Text(text = "6. Publicações, denúncias e moderação\n", fontWeight = FontWeight.Bold, color = DarkText )
        Text(text ="Caso a plataforma disponibilize publicações ou comunicação entre usuárias, conteúdos que contrariem estas regras poderão ser avaliados e, conforme a gravidade e os procedimentos definidos, removidos ou restritos. Advertência, suspensão e encerramento de conta deverão seguir critérios claros, proporcionais e compatíveis com a legislação, considerando possibilidade de contestação quando cabível.", color = DarkText )
        Text(text ="O projeto prevê estudar mecanismos para comunicar conteúdos ou comportamentos inadequados. O canal, o responsável pela análise, o prazo de resposta e as providências aplicáveis ainda precisam ser definidos e testados antes de serem apresentados como serviços disponíveis. Denúncias devem ser tratadas com cuidado e confidencialidade, sem prometer sigilo absoluto.\n", color = DarkText )
           Spacer(Modifier.height(7.dp))
        Text(text = "7. Privacidade e dados pessoais\n", fontWeight = FontWeight.Bold, color = DarkText )
        Text(text ="O tratamento de dados pessoais deverá respeitar a Lei Geral de Proteção de Dados Pessoais (LGPD) e as regras aplicáveis ao uso da internet. A DevApps deverá explicar quais dados coleta, por que precisa deles, com quem os compartilha, por quanto tempo os conserva e como as usuárias poderão exercer seus direitos.", color = DarkText )
        Text(text ="Os Termos de Uso não substituem uma Política de Privacidade. Antes de eventual disponibilização pública, essa política deverá ser preparada com base nas operações de dados realmente previstas. O aceite destes Termos, isoladamente, não representa consentimento válido para qualquer tipo de tratamento de dados.", color = DarkText )
        Text(text ="A usuária poderá exercer os direitos previstos na legislação, conforme a situação, incluindo pedidos de acesso, correção, informação, anonimização, bloqueio e eliminação de dados. O canal específico para esses pedidos precisa ser confirmado.\n", color = DarkText )
           Spacer(Modifier.height(7.dp))
        Text(text ="8. Segurança e incidentes\n", color = DarkText, fontWeight = FontWeight.Bold )
        Text(text ="A DevApps deverá adotar medidas compatíveis com os riscos do aplicativo para proteger contas, informações e sistemas. Nenhum serviço digital está livre de falhas, mas isso não afasta o dever de prevenção e de resposta adequada. Na ocorrência de incidente que possa representar risco ou dano relevante, deverão ser tomadas as medidas legais e técnicas cabíveis, inclusive comunicações exigidas pela regulamentação aplicável.\n", color = DarkText )
           Spacer(Modifier.height(7.dp))
        Text(text ="9. Acessibilidade e uso responsável de recursos tecnológicos\n", color = DarkText, fontWeight = FontWeight.Bold)
        Text(text ="O projeto deve buscar uma experiência fácil de compreender, com textos claros, contraste suficiente e navegação adequada. Caso sejam utilizados recursos de inteligência artificial ou recomendações automatizadas, sua finalidade e limitações deverão ser explicadas, e os riscos de discriminação deverão ser avaliados. Não há, nos documentos analisados, comprovação de que recursos de inteligência artificial já estejam implementados.\n", color = DarkText )
           Spacer(Modifier.height(7.dp))
        Text(text ="10. Direitos autorais e conteúdos de terceiros\n", color = DarkText, fontWeight = FontWeight.Bold)
        Text(text ="A identidade visual, os textos, o código e outros materiais da DevApps podem estar protegidos por direitos autorais e outras normas aplicáveis. O acesso à plataforma não transfere a propriedade desses elementos. Permanecem preservados os direitos das usuárias e de terceiros sobre conteúdos próprios. A utilização de materiais de terceiros deverá respeitar licenças, autorizações e legislação.", color = DarkText)
        Text(text ="A DevApps não garante a veracidade de todas as informações publicadas por terceiros. Isso não exclui seus deveres legais de cuidado e de atuação quando cabíveis. Regras sobre responsabilidade por conteúdo devem observar a legislação e a interpretação jurídica aplicável.\n", color = DarkText)
           Spacer(Modifier.height(7.dp))
        Text(text ="11. Mudanças, suspensão e encerramento\n", color = DarkText, fontWeight = FontWeight.Bold)
        Text(text ="O aplicativo poderá receber atualizações ou passar por períodos de manutenção. Mudanças relevantes nas regras deverão ser comunicadas de forma adequada, com indicação da data da nova versão. Restrições de acesso ou encerramento de conta deverão ser motivados por razões legítimas, tais como violações das regras ou riscos de segurança, observando os direitos das pessoas afetadas.\n", color = DarkText)
           Spacer(Modifier.height(7.dp))
        Text(text ="12. Atendimento, legislação e aceite\n", color = DarkText, fontWeight = FontWeight.Bold)
        Text(text ="Estes Termos se orientam pela legislação brasileira. Antes da disponibilização pública, a DevApps deverá divulgar canais de atendimento válidos para dúvidas, denúncias e solicitações sobre dados pessoais, além da identificação do responsável pelo serviço. Os endereços apresentados no documento original não foram verificados e, por isso, não são reproduzidos como oficiais nesta minuta.", color = DarkText)
        Text(text ="A concordância com os Termos deverá ocorrer por meio claro e identificável, de acordo com a forma real de acesso ao aplicativo. A usuária deverá ter oportunidade de consultar o texto antes de concordar. Sempre que exigido por lei, outras autorizações ou avisos específicos deverão ser apresentados separadamente.\n", color = DarkText)
        Spacer(Modifier.height(10.dp))
        Text(text ="Referências normativas essenciais\n", color = DarkText, fontWeight = FontWeight.W900)
        Text(text ="-BRASIL. Constituição da República Federativa do Brasil de 1988.\n" +
                   "-BRASIL. Lei nº 12.965, de 23 de abril de 2014. Marco Civil da Internet.\n" +
                   "-BRASIL. Lei nº 13.709, de 14 de agosto de 2018. Lei Geral de Proteção de Dados Pessoais.", color = DarkText)

    }
}
