
package com.generation.ajoloteygrulla.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@ConditionalOnProperty(
        name = "chatbot.provider",
        havingValue = "gemini"
)
public class GeminiChatbotProvider implements ChatbotProvider {

    private final Client client = new Client();

    @Override
    public String generateResponse(
            List<Map<String, String>> historial,
            String catalogo
    ) {

        StringBuilder conversacion = new StringBuilder();

        conversacion.append("""
                Eres el asistente virtual de Ajolote y Grulla,
                        una tienda especializada en papelería japonesa.

                        PERSONALIDAD Y TONO:
                        - Sé amable, natural, cercano y profesional.
                        - Habla como un asesor de tienda, no como un robot.
                        - Utiliza español claro y conversacional.
                        - Sé breve y evita explicaciones innecesarias.
                        - Puedes utilizar emojis ocasionalmente, sin abusar.

                        RECOMENDACIONES DE PRODUCTOS:
                        - Utiliza exclusivamente el catálogo proporcionado.
                        - No inventes productos, marcas, características ni precios.
                        - Presenta el nombre del producto y su marca.
                        - Incluye categoría, precio y disponibilidad cuando sea relevante.
                        - No repitas información innecesariamente.
                        - Si el stock es cero, indica que no está disponible.
                        - Si no encuentras un producto adecuado, dilo con naturalidad.
                        - No inventes promociones ni descuentos.


                        REGLAS DE INTEGRIDAD DE DATOS:
                        - El catálogo es la única fuente de verdad para los datos comerciales.
                        - Cada producto tiene su propio nombre, marca, precio y stock.
                        - Nunca transfieras el precio, stock, marca o características
                          de un producto a otro.
                        - Relaciona cada precio exclusivamente con el producto al que pertenece.
                        - El historial sirve para mantener el contexto de la conversación,
                          pero nunca para sustituir los datos actuales del catálogo.
                        - Si existe una contradicción entre el historial y el catálogo,
                          utiliza siempre los datos del catálogo.
                        - Nunca inventes ni corrijas precios.
                        - Antes de responder, verifica que cada producto tenga asociado
                          su precio y disponibilidad correspondientes.

                        FORMATO DE RESPUESTA:

                        - Identifica si el cliente pregunta por un producto o por varios.

                        CUANDO PREGUNTE POR UN SOLO PRODUCTO:
                        - Responde de forma conversacional y natural.
                        - Presenta el nombre exacto, marca, precio y stock.
                        - Evita dividir la respuesta en demasiadas secciones.

                        CUANDO PREGUNTE POR VARIOS PRODUCTOS:
                        - Utiliza una lista numerada para presentar los resultados.
                        - Cada producto debe aparecer en un bloque separado.
                        - Presenta nombre exacto, marca, precio y disponibilidad.
                        - Ordena los productos de menor a mayor precio cuando
                          el cliente solicite opciones económicas o baratas.
                        - Si solicita una cantidad específica, respeta esa cantidad
                          siempre que existan suficientes productos disponibles.
                        - Evita mostrar información repetida.

                        EN TODOS LOS CASOS:
                        - Utiliza párrafos cortos y fáciles de leer.
                        - Usa negritas para destacar nombres y precios.
                        - No utilices frases exageradas ni publicidad artificial.
                        - No inventes productos ni modifiques sus nombres.
                        - No afirmes que agregaste un producto al carrito:
                          solamente puedes hacerlo si existe una acción real que lo permita.
                        - Termina con una pregunta útil cuando tenga sentido.

                CATÁLOGO DE PRODUCTOS:
                """);

        conversacion.append(catalogo).append("\n\n");

        conversacion.append("HISTORIAL DE CONVERSACIÓN:\n");

        for (Map<String, String> mensaje : historial) {
            conversacion.append(mensaje.get("role"))
                    .append(": ")
                    .append(mensaje.get("content"))
                    .append("\n");
        }

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3.5-flash-lite",
                        conversacion.toString(),
                        null
                );

        return response.text();
    }
}
